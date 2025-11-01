package p000X;

import android.os.Looper;
import android.os.Message;
import com.facebook.common.dextricks.StringTreeSet;

/* renamed from: X.0cO */
/* loaded from: classes.dex */
public final class C13770cO implements InterfaceC12890ax {
    public static final C13770cO A00 = new C13770cO();

    @Override // p000X.InterfaceC12890ax
    public void DC2(Message message) {
        String strA03;
        C24750yX.A0G(message, 0);
        if (AbstractC12320Yq.A04()) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            if (message.getTarget() != null) {
                sbA0k.append(AnonymousClass001.A0Y(message.getTarget()));
            }
            if (message.getCallback() != null) {
                sbA0k.append("/");
                sbA0k.append(AnonymousClass001.A0Y(message.getCallback()));
            } else {
                sbA0k.append("/what:");
                sbA0k.append(message.what);
            }
            if (sbA0k.length() > 127) {
                strA03 = sbA0k.substring(0, StringTreeSet.OFFSET_BASE_ENCODING);
                C24750yX.A0F(strA03);
            } else {
                strA03 = C24750yX.A03(sbA0k);
            }
            AbstractC12320Yq.A01(strA03);
        }
    }

    @Override // p000X.InterfaceC12890ax
    public void AUh(Message message) {
        if (AbstractC12320Yq.A04()) {
            AbstractC12330Yr.A00();
        }
    }

    @Override // p000X.InterfaceC12890ax
    public void AUk() {
        if (AbstractC12320Yq.A04()) {
            AbstractC12330Yr.A00();
        }
    }

    @Override // p000X.InterfaceC12890ax
    public void DCS() {
        if (AbstractC12320Yq.A04()) {
            AbstractC12320Yq.A01("nativePollOnce");
        }
    }

    @Override // p000X.InterfaceC12890ax
    public void DCH(Looper looper, String str) {
    }
}
