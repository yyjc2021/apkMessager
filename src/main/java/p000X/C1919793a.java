package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.expression.effect.interactive.metadata.InteractiveEffectMetadata;
import com.facebook.messaging.montage.model.art.EffectItem;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.93a */
/* loaded from: classes5.dex */
public final class C1919793a {
    public final C273418w A00;
    public final C273418w A01;
    public final C4H8 A02;
    public final Map A03;
    public final Set A04;
    public final Set A05;

    public C1919793a(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 65714);
        this.A00 = AbstractC165607oQ.A0T(fbUserSession);
        this.A05 = new CopyOnWriteArraySet();
        this.A03 = AnonymousClass001.A0w();
        this.A04 = AnonymousClass001.A0x();
        this.A02 = new C90k(this, 0);
    }

    public static final void A00(C1919793a c1919793a, long j) {
        InteractiveEffectMetadata interactiveEffectMetadata;
        String str;
        for (AnonymousClass931 anonymousClass931 : c1919793a.A05) {
            FbUserSession fbUserSession = C19p.A07;
            C1919092h c1919092h = anonymousClass931.A00;
            FbUserSession fbUserSessionA04 = C273418w.A04(c1919092h.A06);
            C24750yX.A0G(fbUserSessionA04, 0);
            String strValueOf = String.valueOf(j);
            EffectItem effectItemA04 = ((C8HU) AbstractC93754aD.A0m(c1919092h.A03, fbUserSessionA04, 66018)).A04(strValueOf);
            if (effectItemA04 != null && (interactiveEffectMetadata = effectItemA04.A0F) != null && (str = interactiveEffectMetadata.A00) != null) {
                Set set = c1919092h.A08;
                if (set.contains(str)) {
                    set.remove(str);
                    C273418w.A0E(c1919092h.A05).execute(new ARU(c1919092h, strValueOf));
                }
            }
        }
    }
}
