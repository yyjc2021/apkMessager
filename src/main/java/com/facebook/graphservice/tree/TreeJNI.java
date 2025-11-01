package com.facebook.graphservice.tree;

import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.graphservice.interfaces.PaginationMetadata;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.jni.HybridClassBase;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p000X.AbstractC10760Rg;
import p000X.AbstractC85133xX;
import p000X.C17950lL;
import p000X.C18960nH;

/* loaded from: classes9.dex */
public class TreeJNI extends HybridClassBase implements Tree {
    public final int[] mSetFields;
    public final int mTypeTag;

    static {
        C17950lL.loadLibrary("graphservice-jni-tree");
    }

    public TreeJNI(int i, int[] iArr) {
        this.mTypeTag = i;
        this.mSetFields = iArr;
        if (iArr != null) {
            Arrays.sort(iArr);
        }
    }

    public static final TreeJNI[] filterNullArrayEntries(TreeJNI[] treeJNIArr) {
        if (treeJNIArr == null) {
            return null;
        }
        int length = treeJNIArr.length;
        int i = 0;
        for (TreeJNI treeJNI : treeJNIArr) {
            if (treeJNI == null) {
                i++;
            }
        }
        if (i == 0) {
            return treeJNIArr;
        }
        TreeJNI[] treeJNIArr2 = new TreeJNI[length - i];
        int i2 = 0;
        for (TreeJNI treeJNI2 : treeJNIArr) {
            if (treeJNI2 != null) {
                treeJNIArr2[i2] = treeJNI2;
                i2++;
            }
        }
        return treeJNIArr2;
    }

    public static native TreeJNI fromPando(GraphServiceAsset graphServiceAsset, com.facebook.pando.TreeJNI treeJNI, Class cls, long j, int i, String str);

    private native ImmutableList getBooleanListNative(int i);

    private native boolean getBooleanValueNative(int i);

    private native ImmutableList getDoubleListNative(int i);

    private native double getDoubleValueNative(int i);

    private native ImmutableList getIntListNative(int i);

    private native int getIntValueNative(int i);

    private native ByteBuffer getStringAsNonOwningBufferNative(int i);

    private native ImmutableList getStringListNative(int i);

    private native String getStringNative(int i);

    private native String getStringNative(String str);

    private native ImmutableList getTimeListNative(int i);

    private native long getTimeValueNative(int i);

    private TreeJNI[] getTreeArray(String str, Class cls, int i) {
        if (isFieldUnset(str.hashCode()) || !isValidGraphServicesJNIModel()) {
            return null;
        }
        return filterNullArrayEntries(getTreeArrayNative(str, cls, i));
    }

    private native TreeJNI[] getTreeArrayNative(int i, Class cls, int i2);

    private native TreeJNI[] getTreeArrayNative(String str, Class cls, int i);

    private native TreeJNI getTreeNative(int i, Class cls, int i2);

    private native TreeJNI getTreeNative(String str, Class cls, int i);

    private boolean isFieldUnset(int i) {
        int[] iArr = this.mSetFields;
        return iArr != null && Arrays.binarySearch(iArr, i) < 0;
    }

    private native int rootNodeHashCode();

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        if (this != obj) {
            TreeJNI treeJNI = (TreeJNI) obj;
            if (!AbstractC85133xX.A00 || isDeepEqualBestGuess(treeJNI) != Tree.DeepEqualGuess.TRUE) {
                return AbstractC85133xX.A01 ? isDeepEqual(treeJNI) : super.equals(obj);
            }
        }
        return true;
    }

    public final native boolean fulfillsType(String str);

    public final native ImmutableList getAliases();

    public final ImmutableList getBooleanList(int i) {
        return isFieldUnset(i) ? ImmutableList.m410of() : getBooleanListNative(i);
    }

    public final boolean getBooleanValue(int i) {
        if (isFieldUnset(i)) {
            return false;
        }
        return getBooleanValueNative(i);
    }

    public native Boolean getBooleanVariable(String str);

    public final native ImmutableList getCanonicals();

    public final ImmutableList getDoubleList(int i) {
        return isFieldUnset(i) ? ImmutableList.m410of() : getDoubleListNative(i);
    }

    public final double getDoubleValue(int i) {
        if (isFieldUnset(i)) {
            return 0.0d;
        }
        return getDoubleValueNative(i);
    }

    public final native Tree.FieldType getFieldType(String str);

    public final ImmutableList getIntList(int i) {
        return isFieldUnset(i) ? ImmutableList.m410of() : getIntListNative(i);
    }

    public final int getIntValue(int i) {
        if (isFieldUnset(i)) {
            return 0;
        }
        return getIntValueNative(i);
    }

    public final PaginableList getPaginableTreeList(String str, Class cls, int i) {
        PaginationMetadata paginationMetadata = getPaginationMetadata(str, cls, i);
        TreeJNI[] pandoPaginableTreeArray = isPandoBacked() ? getPandoPaginableTreeArray(str, cls, i) : getTreeArray(str, cls, i);
        String str2 = paginationMetadata.paginationKey;
        if (str2.isEmpty()) {
            str2 = null;
        }
        PaginableList paginableList = new PaginableList(str2, pandoPaginableTreeArray == null ? ImmutableList.m410of() : ImmutableList.copyOf(pandoPaginableTreeArray), paginationMetadata.hasPreviousPage, paginationMetadata.hasNextPage, paginationMetadata.isLoadingPrevious, paginationMetadata.isLoadingNext, paginationMetadata.failedLastLoadPrevious, paginationMetadata.failedLastLoadNext, paginationMetadata.nextPageUUID, paginationMetadata.previousPageUUID, paginationMetadata.endCursor);
        paginableList.mIsPandoBacked = paginationMetadata.isPandoBacked;
        return paginableList;
    }

    public final native PaginationMetadata getPaginationMetadata(String str, Class cls, int i);

    public final TreeJNI[] getPandoPaginableTreeArray(String str, Class cls, int i) {
        return filterNullArrayEntries(getPandoPaginableTreeArrayNative(str, cls, i));
    }

    public final native TreeJNI[] getPandoPaginableTreeArrayNative(String str, Class cls, int i);

    @Override // com.facebook.graphservice.interfaces.Tree
    public final String getString(int i) {
        if (isFieldUnset(i)) {
            return null;
        }
        return getStringNative(i);
    }

    public final ByteBuffer getStringAsNonOwningBuffer(int i) {
        if (isFieldUnset(i)) {
            return null;
        }
        return getStringAsNonOwningBufferNative(i);
    }

    @Override // com.facebook.graphservice.interfaces.Tree
    public final ImmutableList getStringList(int i) {
        return isFieldUnset(i) ? ImmutableList.m410of() : getStringListNative(i);
    }

    public final ImmutableList getTimeList(int i) {
        return isFieldUnset(i) ? ImmutableList.m410of() : getTimeListNative(i);
    }

    public final long getTimeValue(int i) {
        if (isFieldUnset(i)) {
            return 0L;
        }
        return getTimeValueNative(i);
    }

    @Override // com.facebook.graphservice.interfaces.Tree
    public /* bridge */ /* synthetic */ Tree getTree(String str) {
        return getTree(str, TreeJNI.class, 0);
    }

    public final ImmutableList getTreeList(int i, Class cls, int i2) {
        TreeJNI[] treeArray = getTreeArray(i, cls, i2);
        return treeArray != null ? ImmutableList.copyOf(treeArray) : ImmutableList.m410of();
    }

    public native String getTypeName();

    @Override // com.facebook.graphservice.interfaces.Tree
    public final int getTypeTag() {
        return this.mTypeTag;
    }

    public final native boolean hasFieldValue(int i);

    public final native boolean hasFieldValue(String str);

    public final native boolean hasPrimaryKey();

    public int hashCode() {
        int iRootNodeHashCode;
        return ((AbstractC85133xX.A02 || AbstractC85133xX.A00 || AbstractC85133xX.A01) && (iRootNodeHashCode = rootNodeHashCode()) != 0) ? iRootNodeHashCode : super.hashCode();
    }

    public native boolean isDeepEqual(TreeJNI treeJNI);

    public native Tree.DeepEqualGuess isDeepEqualBestGuess(TreeJNI treeJNI);

    @Override // com.facebook.graphservice.interfaces.Tree
    public final native boolean isPandoBacked();

    @Override // com.facebook.graphservice.interfaces.Tree
    public final boolean isValidGraphServicesJNIModel() {
        return isValid();
    }

    @Override // com.facebook.graphservice.interfaces.Tree
    public final boolean isValidGraphServicesJNIModelWithLogging() {
        boolean zIsValidGraphServicesJNIModel = isValidGraphServicesJNIModel();
        if (!zIsValidGraphServicesJNIModel) {
            C18960nH.A0G("InvalidGraphServicesJNIModel", AbstractC10760Rg.A0V("Invalid GraphServices JNI model with type tag: ", getTypeTag()));
        }
        return zIsValidGraphServicesJNIModel;
    }

    public final native void logToFlipper(String str);

    public final native TreeJNI reinterpret(Class cls, int i);

    @Override // com.facebook.graphservice.interfaces.Tree
    public native String toExpensiveHumanReadableDebugString();

    public native String toString();

    private TreeJNI[] getTreeArray(int i, Class cls, int i2) {
        if (!isFieldUnset(i) && isValidGraphServicesJNIModel()) {
            return filterNullArrayEntries(getTreeArrayNative(i, cls, i2));
        }
        return null;
    }

    @NeverInline
    public final TreeJNI getTree(String str, Class cls, int i) {
        if (isFieldUnset(str.hashCode())) {
            return null;
        }
        return getTreeNative(str, cls, i);
    }

    @NeverInline
    public final ImmutableList getTreeList(String str, Class cls, int i) {
        TreeJNI[] treeArray = getTreeArray(str, cls, i);
        if (treeArray != null) {
            return ImmutableList.copyOf(treeArray);
        }
        return ImmutableList.m410of();
    }

    public final TreeJNI getTree(int i, Class cls, int i2) {
        if (isFieldUnset(i)) {
            return null;
        }
        return getTreeNative(i, cls, i2);
    }
}
