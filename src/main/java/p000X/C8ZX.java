package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8ZX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8ZX {
    public Object A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public final Context A04;
    public final C0X0 A05;
    public final FbUserSession A06;
    public final AbstractC90674Kz A08;
    public final InterfaceC165037nE A0A;
    public final InterfaceC22325Ajm A0B;
    public final C6ZT A0C;
    public final C181488gO A0D;
    public final EnumC182458iJ A0E;
    public final C6ZV A0F;
    public final Capabilities A0G;
    public final C4H2 A07 = C1Y9.A02;
    public final C1YE A09 = C1YE.A01;

    public C8ZX(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC165037nE interfaceC165037nE, InterfaceC22325Ajm interfaceC22325Ajm, C6ZT c6zt, C181488gO c181488gO, EnumC182458iJ enumC182458iJ, C6ZV c6zv, Capabilities capabilities) {
        this.A04 = context;
        this.A06 = fbUserSession;
        this.A08 = abstractC90674Kz;
        this.A0D = c181488gO;
        this.A0E = enumC182458iJ;
        this.A0G = capabilities;
        this.A0B = interfaceC22325Ajm;
        this.A0F = c6zv;
        this.A0C = c6zt;
        this.A0A = interfaceC165037nE;
        this.A05 = c0x0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0051 A[Catch: Exception -> 0x0095, all -> 0x009b, TryCatch #3 {Exception -> 0x0095, blocks: (B:5:0x0013, B:7:0x001b, B:23:0x0054, B:25:0x0070, B:27:0x007f, B:29:0x0083, B:31:0x0089, B:32:0x008b, B:22:0x0051, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:36:0x0091, B:37:0x0094), top: B:53:0x0013, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C8ZX c8zx) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        long j;
        MessageRepliedTo messageRepliedTo;
        if (c8zx.A03 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c8zx.A09;
            c1ye.A02("messaging.deletemessage.unsend.messagecontent.UnsendMessageContent");
            try {
                try {
                    Boolean boolBZU = c8zx.A07.BZU("com.facebook.messaging.deletemessage.plugins.unsend.DeletemessageUnsendKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C8ZY.A00;
                        if (i2 != i || (bool = C8ZY.A01) == null) {
                            if (C8ZY.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.deletemessage.unsend.DeletemessageUnsendKillSwitch");
                                try {
                                    try {
                                        C8ZY.A01 = true;
                                        C8ZY.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C8ZY.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        C181488gO c181488gO = c8zx.A0D;
                        FbUserSession fbUserSession = c8zx.A06;
                        C24750yX.A0G(c181488gO, 0);
                        C24750yX.A0G(fbUserSession, 2);
                        C271918d c271918d = new C271918d(67778);
                        Message message = c181488gO.A03;
                        if (!C4IA.A03(message)) {
                            C8Z5 c8z5 = (C8Z5) c271918d.get();
                            C24750yX.A0B(message);
                            if (!c8z5.A00(fbUserSession, message) || (messageRepliedTo = message.A0G) == null || !messageRepliedTo.A01()) {
                                obj = C1Y5.A03;
                            }
                            c8zx.A03 = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                        obj = C1Y5.A02;
                        c8zx.A03 = obj;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                        }
                    }
                } catch (Exception e2) {
                    c8zx.A03 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c8zx.A03 != C1Y5.A03;
    }
}
