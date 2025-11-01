package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.polling.datamodels.PollingDraftOption;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TG3 {
    public Context A00;
    public EnumC198449Za A01;
    public FbUserSession A02;
    public C273418w A03;
    public ThreadKey A04;
    public C56482S9u A05;
    public String A06;
    public List A07;
    public Map A08;
    public boolean A09;

    public static final boolean A00(TG3 tg3) {
        String str = tg3.A06;
        if (str != null) {
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                int i2 = length;
                if (!z) {
                    i2 = i;
                }
                boolean zA1K = AbstractC93764aE.A1K(str, i2);
                if (z) {
                    if (!zA1K) {
                        break;
                    }
                    length--;
                } else if (zA1K) {
                    i++;
                } else {
                    z = true;
                }
            }
            String strA0o = AbstractC93754aD.A0o(length, i, str);
            if (strA0o != null && strA0o.length() != 0) {
                if (AbstractC1072852c.A00(AbstractC57797SvJ.A00, tg3.A07).size() >= 2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A01() {
        String str;
        C56482S9u c56482S9u = this.A05;
        if (c56482S9u == null || this.A04 == null) {
            return;
        }
        String str2 = this.A06;
        ImmutableList immutableListA0d = C18N.A0d(this.A07);
        C24750yX.A0C(ImmutableMap.copyOf(this.A08));
        boolean z = this.A09;
        LithoView lithoView = c56482S9u.A01;
        if (lithoView == null) {
            str = "lithoView";
        } else {
            C27329Csm c27329Csm = c56482S9u.A04;
            if (c27329Csm != null) {
                FbUserSession fbUserSession = c56482S9u.A00;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                boolean zA1U = AbstractC93754aD.A1U(AbstractC165637oT.A04(c56482S9u), 2);
                MigColorScheme migColorScheme = c56482S9u.A06;
                if (migColorScheme == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C26u c26uA00 = C26D.A00(c27329Csm.A00);
                boolean z2 = !zA1U;
                ImmutableList.Builder builder = ImmutableList.builder();
                C24750yX.A0F(builder);
                C41681s6 c41681s6 = c27329Csm.A00;
                C27329Csm.A00(c27329Csm, migColorScheme, builder, c41681s6.A0P(2132030615));
                C58965Tfs c58965Tfs = new C58965Tfs(c27329Csm);
                C58Q c58q = new C58Q();
                c58q.A02 = str2;
                c58q.A01 = migColorScheme;
                c58q.A00 = c58965Tfs;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) c58q);
                C27329Csm.A00(c27329Csm, migColorScheme, builder, c41681s6.A0P(2132030614));
                int size = immutableListA0d.size();
                for (int i = 0; i < size; i++) {
                    PollingDraftOption pollingDraftOption = (PollingDraftOption) immutableListA0d.get(i);
                    EAY eay = c27329Csm.A02;
                    boolean zA1P = AnonymousClass001.A1P(i, immutableListA0d.size() - 1);
                    C18O.A1M(pollingDraftOption, 2, eay);
                    C58S c58s = new C58S();
                    c58s.A00 = i;
                    c58s.A03 = migColorScheme;
                    c58s.A01 = eay;
                    c58s.A04 = zA1P;
                    c58s.A02 = pollingDraftOption;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) c58s);
                }
                if (z2) {
                    String strA0P = c27329Csm.A00.A0P(2132030604);
                    S2B s2b = c27329Csm.A05;
                    C24750yX.A0G(s2b, 4);
                    C1085758e c1085758e = new C1085758e();
                    c1085758e.A02 = strA0P;
                    c1085758e.A03 = z;
                    c1085758e.A01 = migColorScheme;
                    c1085758e.A00 = s2b;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) c1085758e);
                }
                C31881Euy c31881EuyA05 = C32014Exa.A05(c41681s6);
                c31881EuyA05.A2R(fbUserSession);
                c31881EuyA05.A2S(builder.build());
                c31881EuyA05.A01.A04 = c27329Csm.A01;
                c31881EuyA05.A0K();
                c26uA00.A2O(c31881EuyA05);
                if (zA1U) {
                    IHP ihpA05 = C38655ITw.A05(c27329Csm.A00);
                    ihpA05.A01.A00 = fbUserSession;
                    ihpA05.A02.set(0);
                    String strA0P2 = c27329Csm.A00.A0P(2132030604);
                    C38655ITw c38655ITw = ihpA05.A01;
                    c38655ITw.A03 = strA0P2;
                    ihpA05.A02.set(1);
                    c38655ITw.A04 = z;
                    c38655ITw.A01 = c27329Csm.A05;
                    c38655ITw.A02 = migColorScheme;
                    c26uA00.A2O(ihpA05);
                }
                lithoView.A11(c26uA00.A00);
                return;
            }
            str = "viewCreator";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public void A02(int i) {
        if (i < 0 || i >= this.A07.size() - 1) {
            return;
        }
        this.A07.remove(i);
        boolean zA00 = A00(this);
        if (this.A09 != zA00) {
            this.A09 = zA00;
        }
        A01();
    }
}
