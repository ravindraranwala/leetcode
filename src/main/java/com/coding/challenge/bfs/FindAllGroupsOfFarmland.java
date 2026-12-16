package com.coding.challenge.bfs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

class FindAllGroupsOfFarmland {
	private static int[][] MOVES = { { 0, 1 }, { 0, -1 }, { -1, 0 }, { 1, 0 } };
	private static final int FARM_LAND = 1;

	FindAllGroupsOfFarmland() {
		throw new AssertionError();
	}

	public static void main(String[] args) {
		final int[][] land1 = { { 1, 0, 0 }, { 0, 1, 1 }, { 0, 1, 1 } };
		System.out.println(Arrays.deepToString(findFarmland(land1)));

		final int[][] land2 = { { 1, 1 }, { 1, 1 } };
		System.out.println(Arrays.deepToString(findFarmland(land2)));

		final int[][] land3 = { { 0 } };
		System.out.println(Arrays.deepToString(findFarmland(land3)));
	}

	static int[][] findFarmland(int[][] land) {
		final int m = land.length;
		final int n = land[0].length;
		final boolean[][] d = new boolean[m][n];
		final List<int[]> ans = new ArrayList<>();
		for (int i = 0; i < m; i++)
			for (int j = 0; j < n; j++)
				if (!d[i][j] && land[i][j] == FARM_LAND)
					ans.add(bfs(i, j, d, land));
		
		// constructing the solution.
		final int[][] sln = new int[ans.size()][4];
		final int farmLandGroups = ans.size();
		for (int k = 0; k < farmLandGroups; k++)
			sln[k] = ans.get(k);

		return sln;
	}

	private static int[] bfs(int topLeftRow, int topLeftCol, boolean[][] d, int[][] land) {
		final Deque<Vertex> q = new ArrayDeque<>();
		final int m = land.length;
		final int n = land[0].length;
		int bottomRightRow = -1;
		int bottomRightCol = -1;
		q.add(new Vertex(topLeftRow, topLeftCol));
		d[topLeftRow][topLeftCol] = true;
		while (!q.isEmpty()) {
			final Vertex u = q.poll();
			bottomRightRow = u.row;
			bottomRightCol = u.column;
			for (int[] move : MOVES) {
				final int row = u.row + move[0];
				final int col = u.column + move[1];
				if (row >= 0 && row < m && col >= 0 && col < n && !d[row][col] && land[row][col] == FARM_LAND) {
					d[row][col] = true;
					q.add(new Vertex(row, col));
				}
			}
		}
		return new int[] { topLeftRow, topLeftCol, bottomRightRow, bottomRightCol };
	}

	static class Vertex {
		private final int row;
		private final int column;

		Vertex(int row, int column) {
			this.row = row;
			this.column = column;
		}

	}
}
