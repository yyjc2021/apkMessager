package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.avatar.coinflip.repository.AvatarCoinFlipRepository;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseInlineEntityManagerImpl;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AlR */
/* loaded from: classes6.dex */
public final class C22427AlR extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f901$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22427AlR(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        super(0);
        this.f901$t = i;
        this.A00 = obj;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A04 = z;
        this.A01 = obj4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        AbstractC882949k abstractC882949k;
        switch (this.f901$t) {
            case 0:
                C1075453g c1075453g = (C1075453g) this.A02;
                c1075453g.A01(AbstractC42681u7.A02(null, null, new C22797Arp((C2JG) this.A00, (C25169Bra) this.A03, (AvatarCoinFlipRepository) this.A01, null, this.A04), AbstractC93754aD.A10(), 3));
                return AbstractC22352AkD.A0K(new C22396Akw(c1075453g, 49));
            case 1:
                RecyclerView recyclerViewA00 = ((C120855mo) this.A00).A00();
                if (recyclerViewA00 == null || (abstractC882949k = recyclerViewA00.A0K) == null) {
                    return null;
                }
                boolean z = this.A04;
                C2JG c2jg = (C2JG) this.A02;
                int[] iArr = (int[]) this.A01;
                if (z) {
                    Bs8.A06(abstractC882949k, c2jg, iArr);
                    return null;
                }
                if (!(abstractC882949k instanceof LinearLayoutManager)) {
                    return null;
                }
                int iA1r = ((LinearLayoutManager) abstractC882949k).A1r();
                Integer numValueOf = Integer.valueOf(iA1r);
                if (iA1r == -1 || numValueOf == null) {
                    return null;
                }
                if (iA1r < 0) {
                    iA1r = 0;
                }
                AbstractC22353AkE.A1N(c2jg, iA1r);
                return null;
            case 2:
                return new ANV((MigColorScheme) this.A00, ((C140626hx) this.A03).Amx(), (InterfaceC22078AfE) AbstractC22353AkE.A0t(this.A01), (InterfaceC21913AcX) this.A02, this.A04);
            case 3:
                return C186848qi.A01(EnumC149266xR.A0R, new C7sF(), new C22427AlR(2, this.A00, this.A03, this.A02, this.A01, this.A04));
            case 4:
            case 5:
            default:
                return new ANY((MigColorScheme) this.A02, (C167257ry) this.A01, (C0K4) this.A03, (C0K4) this.A00, this.A04);
            case 6:
                Context context = (Context) this.A00;
                FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
                C41996JtR c41996JtR = (C41996JtR) this.A03;
                C23927BRe c23927BRe = (C23927BRe) this.A02;
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(c23927BRe.A02);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                c41996JtR.A05(context, uriA04, fbUserSessionA0M, c23927BRe.A00, c23927BRe.A01, (Function1) this.A01, c23927BRe.A03, this.A04);
                return C0Es.A00;
            case 7:
                C0CN c0cn = new C0CN();
                C0CN c0cn2 = new C0CN();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                List<C23927BRe> list = (List) this.A02;
                for (C23927BRe c23927BRe2 : list) {
                    Context context2 = (Context) this.A00;
                    FbUserSession fbUserSessionA0M2 = AbstractC93754aD.A0M(context2);
                    C41996JtR c41996JtR2 = (C41996JtR) this.A03;
                    Uri uriA042 = null;
                    try {
                        uriA042 = C0C4.A04(c23927BRe2.A02);
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                    c41996JtR2.A05(context2, uriA042, fbUserSessionA0M2, c23927BRe2.A00, c23927BRe2.A01, new C43794KlG(context2, fbUserSessionA0M2, c41996JtR2, arrayListA0t, list, (Function1) this.A01, c0cn, c0cn2, this.A04), c23927BRe2.A03, true);
                }
                return C0Es.A00;
            case 8:
                if (this.A04) {
                    AbstractC22354AkF.A1M((C45441zC) this.A02, 1.0f);
                    AbstractC22354AkF.A1M((C45441zC) this.A00, 0.0f);
                }
                ((C2JG) this.A01).A04(AnonymousClass001.A0K());
                Function0 function0 = ((IRL) this.A03).A09;
                if (function0 != null) {
                    function0.invoke();
                }
                return C0Es.A00;
            case 9:
                C479229a c479229a = (C479229a) this.A02;
                IR3 ir3 = (IR3) this.A03;
                String str = ir3.A06;
                EnumC40028Iys enumC40028Iys = ir3.A04;
                AnonymousClass473 anonymousClass473 = ir3.A00;
                C24750yX.A0G(anonymousClass473, 0);
                C272118f.A01(67762);
                FbUserSession fbUserSession = (FbUserSession) anonymousClass473;
                boolean zA0Z = C34781ei.A0Z(fbUserSession);
                C272118f.A01(67762);
                boolean zA0F = C34781ei.A0F();
                C272118f.A01(67762);
                boolean zA0H = C34781ei.A0H();
                C272118f.A01(67762);
                boolean zA0G = C34781ei.A0G();
                C272118f.A01(67762);
                boolean zA0a = C34781ei.A0a(fbUserSession);
                C272118f.A01(67762);
                boolean zA0I = C34781ei.A0I();
                C272118f.A01(67762);
                SpannableStringBuilder spannableStringBuilderA01 = AbstractC41939Js6.A01(c479229a, enumC40028Iys, str, C34781ei.A00(), zA0Z, true, true, true, zA0F, zA0H, zA0G, zA0a, zA0I, false, AbstractC42038JuL.A0E(c479229a, EnumC40025Iyp.A0X));
                RichResponseInlineEntityManagerImpl richResponseInlineEntityManagerImpl = (RichResponseInlineEntityManagerImpl) this.A00;
                CharSequence charSequenceA01 = richResponseInlineEntityManagerImpl.A01(spannableStringBuilderA01);
                List list2 = ir3.A07;
                CharSequence charSequenceA02 = charSequenceA01;
                if (list2 != null) {
                    charSequenceA02 = charSequenceA01;
                    if (!list2.isEmpty()) {
                        AbstractC165607oQ.A1O(c479229a.A06);
                        charSequenceA02 = richResponseInlineEntityManagerImpl.A02(charSequenceA01, list2);
                    }
                }
                CharSequence charSequence = charSequenceA02;
                if (this.A04) {
                    C201059gI c201059gI = (C201059gI) this.A01;
                    SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(charSequenceA02);
                    c201059gI.A00(spannableStringBuilderA0A);
                    charSequence = spannableStringBuilderA0A;
                }
                return new SpannedString(charSequence);
        }
    }
}
