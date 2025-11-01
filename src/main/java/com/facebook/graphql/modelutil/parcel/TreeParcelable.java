package com.facebook.graphql.modelutil.parcel;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.Tree;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44810L6p;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C58482jf;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class TreeParcelable implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(95);
    public int A00;
    public Tree A01;
    public String A02;
    public byte[] A03;

    public static TreeParcelable A00(Parcel parcel) {
        if (parcel == null) {
            return null;
        }
        String string = parcel.readString();
        if ("default".equals(string)) {
            string = parcel.readString();
        }
        if (string == null) {
            return null;
        }
        int i = parcel.readInt();
        byte[] bArr = new byte[parcel.readInt()];
        parcel.readByteArray(bArr);
        TreeParcelable treeParcelable = new TreeParcelable();
        treeParcelable.A02 = string;
        treeParcelable.A00 = i;
        treeParcelable.A03 = bArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return treeParcelable;
    }

    public static byte[] A01(Tree tree) {
        try {
            ByteBuffer byteBufferSerializeTreeToByteBuffer = C58482jf.A04(GraphServiceAsset.getDefaultConfigName()).serializeTreeToByteBuffer(tree);
            byte[] bArr = new byte[byteBufferSerializeTreeToByteBuffer.limit()];
            byteBufferSerializeTreeToByteBuffer.get(bArr);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(bArr);
                    gZIPOutputStream.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            throw AnonymousClass001.A0L(AbstractC93724aA.A00(661));
        }
    }

    public Tree A02() throws IllegalAccessException, ClassNotFoundException, IOException, IllegalArgumentException, InvocationTargetException {
        Tree treeDeserializeTreeFromByteBuffer = this.A01;
        if (treeDeserializeTreeFromByteBuffer == null) {
            String str = this.A02;
            Class<?> cls = Class.forName(str);
            if (!Tree.class.isAssignableFrom(cls)) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0x("Parcel does not contain valid GraphQL Tree ", str, " ", cls.getSimpleName()));
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.A03);
                try {
                    GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream, 1024);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = gZIPInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                        treeDeserializeTreeFromByteBuffer = C58482jf.A04(GraphServiceAsset.getDefaultConfigName()).deserializeTreeFromByteBuffer(ByteBuffer.wrap(byteArrayOutputStream.toByteArray()), cls, this.A00);
                        gZIPInputStream.close();
                        byteArrayInputStream.close();
                        byteArrayOutputStream.close();
                        this.A01 = treeDeserializeTreeFromByteBuffer;
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                    throw th;
                } finally {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th);
                }
            }
        }
        return treeDeserializeTreeFromByteBuffer;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        String str = this.A02;
        int i2 = this.A00;
        byte[] bArr = this.A03;
        parcel.writeString("default");
        parcel.writeString(str);
        parcel.writeInt(i2);
        parcel.writeInt(bArr.length);
        parcel.writeByteArray(bArr);
    }
}
