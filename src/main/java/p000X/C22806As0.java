package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.As0 */
/* loaded from: classes6.dex */
public final class C22806As0 {
    public static final StaticUnitConfig A04 = AbstractC26334Cbl.A00();
    public final C273418w A03 = C273318u.A00(67498);
    public final C273418w A02 = C273318u.A00(67497);
    public final C273418w A00 = C273518x.A00(67864);
    public final C273418w A01 = C273318u.A00(82773);

    public final ImmutableList A00(Context context, FbUserSession fbUserSession, EnumC37081iu enumC37081iu, ImmutableList immutableList, Long l) throws Resources.NotFoundException {
        Object c4p;
        C24750yX.A0I(context, fbUserSession);
        C24750yX.A0G(enumC37081iu, 3);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (l != null) {
            ((C27394CuH) C273418w.A0D(this.A01)).A00(builder, immutableList, l.longValue());
        } else if (!immutableList.isEmpty() || enumC37081iu == EnumC37081iu.A05) {
            C273418w.A0G(this.A01);
            C22476AmG c22476AmG = new C22476AmG(23, this, fbUserSession);
            Iterator<E> it = immutableList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                E6T e6t = (E6T) next;
                if (e6t instanceof C30433EMw) {
                    c4p = c22476AmG.invoke(context, ((C30433EMw) e6t).A00);
                    if (c4p != null) {
                        builder.add(c4p);
                    }
                } else {
                    if (!(e6t instanceof BVI)) {
                        throw C18N.A16();
                    }
                    if (i != AnonymousClass001.A05(immutableList) && !(immutableList.get(i + 1) instanceof BVI)) {
                        BVI bvi = (BVI) e6t;
                        c4p = new C4P(A04, bvi.A01, bvi.A00);
                        builder.add(c4p);
                    }
                }
                i = i2;
            }
        }
        C477428f c477428fA00 = ((C477228d) C273418w.A0D(this.A02)).A00(A04, enumC37081iu);
        if (c477428fA00 != null) {
            builder.add((Object) c477428fA00);
        }
        return C1C4.A01(builder);
    }
}
