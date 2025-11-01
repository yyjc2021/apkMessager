package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.7uv */
/* loaded from: classes5.dex */
public final class C168837uv {
    public final C273418w A00 = C273518x.A00(67762);

    private final Integer A00(ThreadKey threadKey, List list) {
        boolean zA16 = threadKey.A16();
        if (zA16) {
            C9HX c9hx = (C9HX) AbstractC12100Xa.A0V(list);
            if ((c9hx != null ? c9hx.A04 : null) == C9YZ.A05 && (!(list instanceof Collection) || !list.isEmpty())) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((C9HX) it.next()).A09 != null) {
                        C273418w.A0G(this.A00);
                        if (C34781ei.A0J()) {
                            return C0RG.A0Y;
                        }
                    }
                }
            }
        }
        if (zA16) {
            C9HX c9hx2 = (C9HX) AbstractC12100Xa.A0V(list);
            if ((c9hx2 != null ? c9hx2.A04 : null) == C9YZ.A06) {
                return C0RG.A0N;
            }
            if (C18N.A1X(C273418w.A09(this.A00), 36321052367340632L)) {
                return C0RG.A0C;
            }
        }
        C9HX c9hx3 = (C9HX) AbstractC12100Xa.A0V(list);
        if ((c9hx3 != null ? c9hx3.A04 : null) == C9YZ.A07) {
            return C0RG.A0j;
        }
        if (threadKey.A1P()) {
            return C0RG.A15;
        }
        C9HX c9hx4 = (C9HX) AbstractC12100Xa.A0V(list);
        return (c9hx4 != null ? c9hx4.A04 : null) == C9YZ.A02 ? C0RG.A1G : C0RG.A00;
    }

    public final C194919Hg A01(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C147186tn c147186tn, Integer num, List list, boolean z, boolean z2) {
        C24750yX.A0G(fbUserSession, 1);
        switch (A00(threadKey, list).intValue()) {
            case 2:
                return z2 ? new C194919Hg(null, null, num, null, null, null, null, 60.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((MigColorScheme) AbstractC272018e.A07(context, 66204)).B7S(), 1, 0, 0, 0, 2, 62914012, false, false, false, false) : new C194919Hg(null, null, null, null, null, null, null, 60.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, c147186tn.A00, 1, 0, 0, 0, 2, 67108316, false, false, false, false);
            case 3:
                C1CO.A03();
                return new C194919Hg(null, null, null, null, null, null, null, 60.0f, 0.0f, 8.0f, z ? 38.0f : 4.0f, 0.0f, 1.0f, 18.0f, 0.0f, c147186tn.A00, 1, 15, 0, 0, 2, 66908632, false, false, false, false);
            case 4:
                return new C194919Hg(null, null, null, null, null, null, null, 100.0f, 160.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, c147186tn.A03.CsH(C0RG.A0c), 0, 15, 16, 16, 2, 67107842, true, true, false, false);
            case 5:
                return new C194919Hg(null, null, null, null, null, null, null, 80.0f, 0.0f, 0.0f, 0.0f, 60.0f, 0.0f, 0.0f, 0.0f, c147186tn.A03.CsH(C0RG.A0c), 0, 0, 0, 0, 0, 67096542, false, false, true, false);
            case 6:
            default:
                return new C194919Hg(null, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, c147186tn.A03.CsH(C0RG.A0c), 0, 0, 0, 0, 0, 67108862, false, false, false, false);
            case 7:
                return new C194919Hg(null, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 60.0f, 0.0f, 0.0f, 0.0f, c147186tn.A03.CsH(C0RG.A0c), 0, 0, 0, 0, 0, 67096574, false, false, true, false);
            case 8:
                return new C194919Hg(null, 13, null, 12, 12, 7, null, 0.0f, 0.0f, 0.0f, 4.0f, 0.0f, 0.0f, 0.0f, 0.0f, c147186tn.A03.CsH(C0RG.A0c), 0, 0, 0, 0, 0, 8366078, false, false, true, false);
        }
    }

    public final Integer A02(FbUserSession fbUserSession, ThreadKey threadKey, List list) {
        int i;
        C24750yX.A0G(fbUserSession, 0);
        Integer numA00 = A00(threadKey, list);
        if (numA00 == C0RG.A0Y) {
            if (AbstractC30428EMr.A00().A01() == null) {
                return null;
            }
            i = 2132023659;
        } else if (numA00 == C0RG.A0j) {
            i = 2132020947;
        } else if (numA00 == C0RG.A15) {
            i = 2132031285;
        } else {
            if (numA00 != C0RG.A1G) {
                return null;
            }
            i = 2132033671;
        }
        return Integer.valueOf(i);
    }
}
