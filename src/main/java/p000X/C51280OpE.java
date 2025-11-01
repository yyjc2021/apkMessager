package p000X;

import com.facebook.systrace.SystraceMessage;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.HashMap;

/* renamed from: X.OpE, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51280OpE {
    public final C51287OpU A00;
    public final HashMap A01 = new HashMap(64);

    public C51280OpE(C51287OpU c51287OpU) {
        this.A00 = c51287OpU;
    }

    public synchronized C56344S1w A00(String str) {
        C56344S1w c56344S1w;
        HashMap map = this.A01;
        c56344S1w = (C56344S1w) map.get(str);
        if (c56344S1w == null) {
            try {
                C51287OpU c51287OpU = this.A00;
                InterfaceC24810yd interfaceC24810yd = SystraceMessage.A00;
                AbstractC24680yQ abstractC24680yQA00 = SystraceMessage.A00(interfaceC24810yd, "MetadataDeserializer.readEntireNamespace", 4L);
                abstractC24680yQA00.A01(str, "type");
                abstractC24680yQA00.A00();
                try {
                    String parent = AnonymousClass001.A0G(str.replace(".", "/")).getParent();
                    for (String str2 : parent == null ? new String[0] : c51287OpU.A00.list(parent)) {
                        if (str2.endsWith(".meta")) {
                            AbstractC24680yQ abstractC24680yQA002 = SystraceMessage.A00(interfaceC24810yd, "MetadataDeserializer.parse", 4L);
                            abstractC24680yQA002.A01(str2, "structGroup");
                            abstractC24680yQA002.A00();
                            C51285OpS c51285OpS = new C51285OpS(new DataInputStream(c51287OpU.A00.open(AbstractC10760Rg.A0k(parent, "/", str2))), map);
                            try {
                                DataInputStream dataInputStream = c51285OpS.A02;
                                c51285OpS.A00 = dataInputStream.readBoolean();
                                int i = dataInputStream.readShort();
                                c51285OpS.A01 = new String[i];
                                for (int i2 = 0; i2 < i; i2++) {
                                    c51285OpS.A01[i2] = dataInputStream.readUTF();
                                }
                                short s = dataInputStream.readShort();
                                for (int i3 = 0; i3 < s; i3++) {
                                    int i4 = dataInputStream.readShort();
                                    C56345S1y[] c56345S1yArr = new C56345S1y[i4];
                                    for (int i5 = 0; i5 < i4; i5++) {
                                        c56345S1yArr[i5] = new C56345S1y(C51285OpS.A00(c51285OpS), c51285OpS.A00 ? dataInputStream.readUTF() : null, dataInputStream.readShort());
                                    }
                                    c51285OpS.A03.put(c51285OpS.A01[i3], new C56344S1w(c56345S1yArr));
                                }
                                c51285OpS.close();
                                AbstractC56339S1j.A00();
                            } catch (Throwable th) {
                                try {
                                    c51285OpS.close();
                                } catch (Throwable th2) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                }
                                throw th;
                            }
                        }
                    }
                    c56344S1w = (C56344S1w) map.get(str);
                    if (c56344S1w == null) {
                        throw AbstractC10760Rg.A06("No type found for ", str);
                    }
                } catch (Throwable th3) {
                    throw th3;
                } finally {
                    AbstractC56339S1j.A00();
                }
            } catch (IOException e) {
                throw C18N.A0r(AbstractC10760Rg.A0Z("Failed to find ", str), e);
            }
        }
        return c56344S1w;
    }
}
