package com.facebook.graphservice.interfaces;

import com.facebook.graphservice.interfaces.GraphQLService;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.Executor;
import p000X.C48022MsF;
import p000X.N41;

/* loaded from: classes9.dex */
public class PaginableList extends N41 {
    public static final String MISSING_PAGINATION_KEY = "MISSING_PAGINATION_KEY";
    public final String mEndCursor;
    public final boolean mFailedLastLoadNext;
    public final boolean mFailedLastLoadPrevious;
    public boolean mIsPandoBacked;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PaginableList(String str, ImmutableList immutableList, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str2, String str3, String str4) {
        boolean z7;
        String str5 = str == null ? MISSING_PAGINATION_KEY : str;
        if (!z5) {
            z7 = z6;
        }
        super(str5, immutableList, z, z2, z3, z4, str3, str2, null, z7, null);
        this.mIsPandoBacked = false;
        this.mFailedLastLoadPrevious = z5;
        this.mFailedLastLoadNext = z6;
        this.mEndCursor = str4;
    }

    public static PaginableList withMetadata(ImmutableList immutableList, PaginableList paginableList) {
        PaginableList paginableList2 = new PaginableList(paginableList.paginationKey, immutableList, paginableList.hasPreviousPage, paginableList.hasNextPage, paginableList.isLoadingPrevious, paginableList.isLoadingNext, paginableList.mFailedLastLoadPrevious, paginableList.mFailedLastLoadNext, paginableList.nextPageUUID, paginableList.previousPageUUID, paginableList.mEndCursor);
        if (paginableList.mIsPandoBacked) {
            paginableList2.mIsPandoBacked = true;
        }
        return paginableList2;
    }

    public static PaginableList withoutPaging(ImmutableList immutableList) {
        return new PaginableList(null, immutableList, false, false, false, false, false, false, null, null, null);
    }

    public static PaginableList withoutPagingWithStatus(ImmutableList immutableList, boolean z) {
        return new PaginableList(null, immutableList, false, false, false, z, false, false, null, null, null);
    }

    public void appendEdgeWithService(GraphQLService graphQLService, Tree tree) {
        String str = this.paginationKey;
        if (str.equals(MISSING_PAGINATION_KEY)) {
            return;
        }
        if (this.mIsPandoBacked) {
            graphQLService.pandoAppendEdgeForKey(str, tree);
        } else {
            graphQLService.appendEdgeForKey(str, tree);
        }
    }

    public boolean failedLastLoadNext() {
        return this.mFailedLastLoadNext;
    }

    public boolean failedLastLoadPrevious() {
        return this.mFailedLastLoadPrevious;
    }

    public String getEndCursorDO_NOT_USE() {
        return this.mEndCursor;
    }

    public GraphQLService.Token loadNextPageWithService(GraphQLService graphQLService, C48022MsF c48022MsF, Executor executor, String str) {
        String str2 = this.paginationKey;
        if (str2.equals(MISSING_PAGINATION_KEY)) {
            return null;
        }
        boolean z = this.mIsPandoBacked;
        int i = c48022MsF.A01;
        return z ? graphQLService.pandoLoadNextPageForKey(str2, i, c48022MsF.A00, false, Collections.unmodifiableMap(Collections.emptyMap()), c48022MsF.A02, str, executor) : graphQLService.loadNextPageForKey(str2, i, c48022MsF.A00, false, Collections.unmodifiableMap(Collections.emptyMap()), c48022MsF.A02, executor, str, false);
    }

    public GraphQLService.Token loadPreviousPageWithService(GraphQLService graphQLService, C48022MsF c48022MsF, Executor executor, String str) {
        String str2 = this.paginationKey;
        if (str2.equals(MISSING_PAGINATION_KEY)) {
            return null;
        }
        boolean z = this.mIsPandoBacked;
        int i = c48022MsF.A01;
        Map mapUnmodifiableMap = Collections.unmodifiableMap(Collections.emptyMap());
        GraphQLService.OperationCallbacks operationCallbacks = c48022MsF.A02;
        return z ? graphQLService.pandoLoadPreviousPageForKey(str2, i, str, mapUnmodifiableMap, operationCallbacks, executor) : graphQLService.loadPreviousPageForKey(str2, i, mapUnmodifiableMap, operationCallbacks, executor, str, false);
    }

    public void prependEdgeWithService(GraphQLService graphQLService, Tree tree) {
        String str = this.paginationKey;
        if (str.equals(MISSING_PAGINATION_KEY)) {
            return;
        }
        if (this.mIsPandoBacked) {
            graphQLService.pandoPrependEdgeForKey(str, tree);
        } else {
            graphQLService.prependEdgeForKey(str, tree);
        }
    }

    public void replaceEdgeWithService(GraphQLService graphQLService, Tree tree, String str) {
        String str2 = this.paginationKey;
        if (str2.equals(MISSING_PAGINATION_KEY)) {
            return;
        }
        graphQLService.replaceEdgeForKey(str2, tree, str);
    }

    public PaginableList setIsPandoBacked(boolean z) {
        this.mIsPandoBacked = z;
        return this;
    }

    public GraphQLService.Token loadNextPageWithService(GraphQLService graphQLService, C48022MsF c48022MsF, Executor executor) {
        return loadNextPageWithService(graphQLService, c48022MsF, executor, "");
    }

    public GraphQLService.Token loadPreviousPageWithService(GraphQLService graphQLService, C48022MsF c48022MsF, Executor executor) {
        return loadPreviousPageWithService(graphQLService, c48022MsF, executor, "");
    }
}
