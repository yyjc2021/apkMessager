package com.facebook.graphservice.tree;

import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.jni.HybridClassBase;
import com.google.common.base.Preconditions;
import p000X.AbstractC10760Rg;
import p000X.C0RU;
import p000X.C17950lL;
import p000X.ECE;
import p000X.UB1;

/* loaded from: classes4.dex */
public class TreeBuilderJNI extends HybridClassBase implements UB1 {
    public final int mTypeTag;

    static {
        C17950lL.loadLibrary("graphservice-jni-tree");
    }

    public TreeBuilderJNI(int i) {
        this.mTypeTag = i;
    }

    private native TreeJNI getResultJNI(Class cls, int i);

    private native TreeJNI[] getTreeJNIListByAddingTreeToList(TreeJNI treeJNI, Class cls, int i, Iterable iterable);

    private native TreeBuilderJNI setTreeBuilderJNI(String str, String str2, String str3, TreeBuilderJNI treeBuilderJNI);

    private native TreeBuilderJNI setTreeBuilderJNIList(String str, String str2, String str3, Iterable iterable);

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.UB1
    /* renamed from: setTreeJNI, reason: merged with bridge method [inline-methods] */
    public native TreeBuilderJNI setTree(String str, TreeJNI treeJNI);

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.UB1
    /* renamed from: setTreeJNIExcludingParams, reason: merged with bridge method [inline-methods] */
    public native TreeBuilderJNI setTreeFaster_UNSAFE(String str, TreeJNI treeJNI);

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.UB1
    /* renamed from: setTreeJNIList, reason: merged with bridge method [inline-methods] */
    public native TreeBuilderJNI setTreeList(String str, Iterable iterable);

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.UB1
    /* renamed from: setTreeJNIListExcludingParams, reason: merged with bridge method [inline-methods] */
    public native TreeBuilderJNI setTreeListFaster_UNSAFE(String str, Iterable iterable);

    @Override // p000X.UB1
    public Tree getResult(Class cls, int i) {
        TreeJNI resultJNI = getResultJNI(cls, i);
        if (resultJNI.getTypeTag() == i) {
            return resultJNI;
        }
        Preconditions.checkState(false);
        throw C0RU.createAndThrow();
    }

    public final native boolean hasPrimaryKey();

    public final native TreeBuilderJNI setBoolean(String str, Boolean bool);

    public final native TreeBuilderJNI setBooleanList(String str, Iterable iterable);

    @Override // p000X.UB1
    public final native TreeBuilderJNI setDouble(String str, Double d);

    @Override // p000X.UB1
    public final native TreeBuilderJNI setDoubleList(String str, Iterable iterable);

    public final native TreeBuilderJNI setInt(String str, Integer num);

    @Override // p000X.UB1
    public final native TreeBuilderJNI setIntList(String str, Iterable iterable);

    public final native TreeBuilderJNI setNull(String str);

    public final TreeBuilderJNI setPaginableTreeList(String str, PaginableList paginableList) {
        String strA00 = ECE.A00(136);
        String strA0Z = AbstractC10760Rg.A0Z(strA00, "_has_previous_page");
        return setBoolean(strA0Z, Boolean.valueOf(paginableList.hasPreviousPage)).setBoolean(AbstractC10760Rg.A0Z(strA00, "_has_next_page"), Boolean.valueOf(paginableList.hasNextPage)).setTreeList(strA00, paginableList.list);
    }

    public final native TreeBuilderJNI setString(String str, String str2);

    @Override // p000X.UB1
    public final native TreeBuilderJNI setStringList(String str, Iterable iterable);

    @Override // p000X.UB1
    public final native TreeBuilderJNI setTime(String str, Long l);

    public final native TreeBuilderJNI setTimeList(String str, Iterable iterable);

    public final TreeBuilderJNI setTreeBuilder(String str, String str2, String str3, UB1 ub1) {
        return setTreeBuilderJNI(str, str2, str3, (TreeBuilderJNI) ub1);
    }

    @Override // p000X.UB1
    public final TreeBuilderJNI setTree(String str, Tree tree) {
        return setTree(str, (TreeJNI) tree);
    }

    @Override // p000X.UB1
    public final TreeBuilderJNI setTreeList(String str, Iterable iterable) {
        return setTreeList(str, iterable);
    }
}
