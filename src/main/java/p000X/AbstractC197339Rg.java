package p000X;

import androidx.fragment.app.FragmentActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;

/* renamed from: X.9Rg */
/* loaded from: classes5.dex */
public abstract class AbstractC197339Rg extends AbstractC191338zW {
    public void A0d(MigColorScheme migColorScheme) {
        C176308Kz c176308Kz = (C176308Kz) this;
        C24750yX.A0G(migColorScheme, 0);
        C273418w c273418wA00 = AbstractC29061Hl.A00(c176308Kz.A00, c176308Kz.A01, 66479);
        if (C8r3.A0S(c176308Kz)) {
            C0M4 c0m4 = c273418wA00.A00;
            if (AbstractC165627oS.A0n(c0m4) != null) {
                FragmentActivity fragmentActivityA0K = AbstractC165627oS.A0K(((InterfaceC22317Aje) C8r3.A0N(c176308Kz)).getContext());
                VideoChatLink videoChatLinkA0n = AbstractC165627oS.A0n(c0m4);
                if (videoChatLinkA0n == null) {
                    throw AnonymousClass001.A0O();
                }
                String str = videoChatLinkA0n.A0H;
                UserKey userKeyA08 = ((C40611px) c0m4.get()).A08();
                if (fragmentActivityA0K == null || userKeyA08 == null || str == null) {
                    return;
                }
                HRJ hrj = (HRJ) C273418w.A0D(c176308Kz.A05);
                ThreadKey threadKeyA0A = ThreadKey.A0A(0L);
                C0X0 c0x0BH4 = fragmentActivityA0K.BH4();
                C24750yX.A0C(c0x0BH4);
                hrj.D9p(c0x0BH4, EnumC113335Tj.A0q, threadKeyA0A, migColorScheme, userKeyA08, EnumC113315Th.A0M, str);
            }
        }
    }

    public void A0e(MigColorScheme migColorScheme) {
        C176308Kz c176308Kz = (C176308Kz) this;
        C24750yX.A0G(migColorScheme, 0);
        C273418w c273418wA00 = AbstractC29061Hl.A00(c176308Kz.A00, c176308Kz.A01, 66479);
        if (C8r3.A0S(c176308Kz)) {
            C0M4 c0m4 = c273418wA00.A00;
            if (AbstractC165627oS.A0n(c0m4) != null) {
                FragmentActivity fragmentActivityA0K = AbstractC165627oS.A0K(((InterfaceC22317Aje) C8r3.A0N(c176308Kz)).getContext());
                VideoChatLink videoChatLinkA0n = AbstractC165627oS.A0n(c0m4);
                if (videoChatLinkA0n == null) {
                    throw AnonymousClass001.A0O();
                }
                String str = videoChatLinkA0n.A0F;
                UserKey userKeyA08 = ((C40611px) c0m4.get()).A08();
                if (fragmentActivityA0K == null || userKeyA08 == null || str == null) {
                    return;
                }
                HRJ hrj = (HRJ) C273418w.A0D(c176308Kz.A05);
                ThreadKey threadKeyA0A = ThreadKey.A0A(0L);
                C0X0 c0x0BH4 = fragmentActivityA0K.BH4();
                C24750yX.A0C(c0x0BH4);
                hrj.D9p(c0x0BH4, EnumC113335Tj.A0q, threadKeyA0A, migColorScheme, userKeyA08, EnumC113315Th.A0A, str);
            }
        }
    }
}
