package p000X;

import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.5Jp */
/* loaded from: classes4.dex */
public final class C111275Jp {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public final Object A05 = new Object();
    public final C17340kF A04 = new C17340kF(MapboxConstants.ANIMATION_DURATION);

    public final void A00(DataInputStream dataInputStream) {
        synchronized (this.A05) {
            this.A00 = dataInputStream.readLong();
            this.A01 = dataInputStream.readLong();
            this.A02 = dataInputStream.readLong();
            this.A03 = dataInputStream.readLong();
            int i = dataInputStream.readInt();
            for (int i2 = 0; i2 < i; i2++) {
                dataInputStream.readUTF();
                int i3 = dataInputStream.readInt();
                for (int i4 = 0; i4 < i3; i4++) {
                    long j = dataInputStream.readLong();
                    long j2 = dataInputStream.readLong();
                    Preconditions.checkArgument(AbstractC93754aD.A1S((j > j2 ? 1 : (j == j2 ? 0 : -1))), AbstractC10760Rg.A0w("From must be lower than to [", ", ", ")", j, j2));
                    this.A02 += j2 - j;
                }
            }
        }
    }

    public final void A01(DataOutputStream dataOutputStream) {
        synchronized (this.A05) {
            dataOutputStream.writeLong(this.A00);
            dataOutputStream.writeLong(this.A01);
            dataOutputStream.writeLong(this.A02);
            dataOutputStream.writeLong(this.A03);
            LinkedHashMap linkedHashMapA06 = this.A04.A06();
            dataOutputStream.writeInt(linkedHashMapA06.size());
            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA06);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                String strA0j = AnonymousClass001.A0j(entryA13);
                List list = (List) entryA13.getValue();
                dataOutputStream.writeUTF(strA0j);
                dataOutputStream.writeInt(list != null ? list.size() : 0);
                if (list != null) {
                    Iterator it = list.iterator();
                    if (it.hasNext()) {
                        it.next();
                        throw AnonymousClass001.A0R("from");
                    }
                }
            }
        }
    }
}
