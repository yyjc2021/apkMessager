package com.facebook.graphservice.serialization;

import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.interfaces.TreeSerializer;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.jni.HybridData;
import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C17950lL;

/* loaded from: classes4.dex */
public class TreeSerializerJNI implements TreeSerializer {
    public final HybridData mHybridData;

    static {
        C17950lL.loadLibrary("graphservice-jni-serialization");
    }

    public TreeSerializerJNI(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    private native TreeJNI deserializeTreeFromByteBufferNative(ByteBuffer byteBuffer, Class cls, int i, boolean z, boolean z2);

    private native TreeJNI deserializeTreeNative(String str, Class cls, int i, int i2, int i3, boolean z, boolean z2);

    private native int serializeTreeNative(TreeJNI treeJNI, String str, boolean z, boolean z2);

    private native ByteBuffer serializeTreeToByteBufferNative(TreeJNI treeJNI, boolean z);

    @Override // com.facebook.graphservice.interfaces.TreeSerializer
    public Tree deserializeTree(String str, Class cls, int i) {
        return deserializeTreeNative(str, cls, i, 0, 0, false, false);
    }

    @Override // com.facebook.graphservice.interfaces.TreeSerializer
    public Tree deserializeTreeFromByteBuffer(ByteBuffer byteBuffer, Class cls, int i) {
        ByteBuffer byteBuffer2 = byteBuffer;
        if (!byteBuffer.isDirect()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.capacity());
            if (!byteBufferAllocateDirect.isDirect()) {
                throw AnonymousClass001.A0q("Direct ByteBuffer is not supported on this platform");
            }
            byteBufferAllocateDirect.put(byteBuffer.duplicate());
            byteBufferAllocateDirect.position(0);
            byteBuffer2 = byteBufferAllocateDirect;
        }
        return deserializeTreeFromByteBufferNative(byteBuffer2, cls, i, false, false);
    }

    @Override // com.facebook.graphservice.interfaces.TreeSerializer
    public int serializeTree(Tree tree, String str) {
        Preconditions.checkNotNull(tree);
        Preconditions.checkArgument(tree.isValidGraphServicesJNIModelWithLogging());
        return serializeTreeNative((TreeJNI) tree, str, false, false);
    }

    @Override // com.facebook.graphservice.interfaces.TreeSerializer
    public ByteBuffer serializeTreeToByteBuffer(Tree tree) {
        if (tree != null) {
            boolean zIsValidGraphServicesJNIModelWithLogging = tree.isValidGraphServicesJNIModelWithLogging();
            if (zIsValidGraphServicesJNIModelWithLogging) {
                return serializeTreeToByteBufferNative((TreeJNI) tree, false);
            }
            Preconditions.checkArgument(zIsValidGraphServicesJNIModelWithLogging);
        } else {
            Preconditions.checkNotNull(tree);
        }
        throw C0RU.createAndThrow();
    }
}
