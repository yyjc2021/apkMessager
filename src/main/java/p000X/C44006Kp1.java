package p000X;

import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kp1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C44006Kp1 extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f2618$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44006Kp1(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        super(2);
        this.f2618$t = i;
        this.A02 = obj;
        this.A07 = obj2;
        this.A06 = obj3;
        this.A01 = obj4;
        this.A05 = obj5;
        this.A04 = obj6;
        this.A03 = obj7;
        this.A00 = obj8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        INN inn;
        if (this.f2618$t == 0) {
            LyricsEntry lyricsEntry = (LyricsEntry) obj;
            boolean zA1a = AbstractC22360AkL.A1a(obj2, lyricsEntry);
            ((C2JG) this.A02).A03(lyricsEntry);
            if (zA1a) {
                long j = lyricsEntry.A01;
                C25224Bsb c25224Bsb = (C25224Bsb) this.A07;
                long j2 = c25224Bsb.A06.A00 - c25224Bsb.A00;
                if (j > j2) {
                    j = j2;
                }
                C27547CxE c27547CxE = (C27547CxE) this.A06;
                C25224Bsb.A07((C1075453g) this.A05, (C2JG) this.A04, (C2JG) this.A03, (C2JG) this.A00, (C120855mo) this.A01, c25224Bsb, c27547CxE, j * c27547CxE.A04, true);
            }
            return C0Es.A00;
        }
        C120955my c120955my = (C120955my) obj;
        JWN jwn = (JWN) obj2;
        boolean zA0Q = C24750yX.A0Q(0, c120955my, jwn);
        boolean zA1S = AnonymousClass001.A1S(jwn.A00());
        C2JG c2jg = (C2JG) this.A04;
        boolean zA1S2 = AnonymousClass001.A1S(c2jg.A00());
        Number number = (Number) c2jg.A00();
        int i = jwn.A00;
        if (number != null) {
            z = number.intValue() == i;
        }
        if (zA1S && zA1S2) {
            z2 = true;
            if (z) {
            }
        } else {
            z2 = false;
        }
        if ((jwn instanceof C39505Iq8) || (jwn instanceof C39504Iq7)) {
            IRN irn = (IRN) this.A07;
            return IRN.A05(c120955my, (C29X) this.A02, (C29X) AbstractC93744aC.A0h((Map) this.A03, i), irn, jwn, new C30002E4r(9, irn, c2jg, jwn), z2, false);
        }
        if (jwn instanceof C39502Iq5) {
            List list = ((C39502Iq5) jwn).A00;
            IRN irn2 = (IRN) this.A07;
            float f = irn2.A02 == ImageAspectRatio.A02 ? 0.9f : 1.25f;
            Function3 function3 = (Function3) this.A06;
            Function2 function2 = irn2.A0C;
            Function0 function0 = irn2.A08;
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61672qw.A00(null, C0RG.A00, 100.0f, 0);
            AbstractC93764aE.A0k(zA0Q ? 1 : 0, list, function3, function2);
            IN9 in9 = new IN9();
            in9.A02 = list;
            in9.A00 = f;
            in9.A05 = function3;
            in9.A04 = function2;
            in9.A03 = function0;
            in9.A01 = c29xA00;
            inn = in9;
        } else if (jwn instanceof C39503Iq6) {
            C39503Iq6 c39503Iq6 = (C39503Iq6) jwn;
            String str = c39503Iq6.A01;
            String str2 = c39503Iq6.A00;
            C29Y c29y2 = C29X.A02;
            C29X c29xA0I = AbstractC22362AkN.A0I(C61672qw.A00(null, C0RG.A00, 100.0f, 0), 16.0d, 0);
            C24750yX.A0H(str, zA0Q ? 1 : 0, str2);
            C38443ILo c38443ILo = new C38443ILo();
            c38443ILo.A02 = str;
            c38443ILo.A01 = str2;
            c38443ILo.A00 = c29xA0I;
            inn = c38443ILo;
        } else {
            if (jwn instanceof C39501Iq4) {
                return new C25088BqH(EnumC40033Iyx.A2Q, EnumC40033Iyx.A0G, EnumC40028Iys.A13, (Function1) this.A01, (Function1) this.A05, null, null);
            }
            if (!(jwn instanceof C39500Iq3)) {
                throw C18N.A16();
            }
            IRN irn3 = (IRN) this.A07;
            C43750KkY c43750KkYA00 = C43750KkY.A00(irn3, 43);
            if (irn3.A01 != null) {
                AbstractC165607oQ.A1O(c120955my.A00);
            }
            Object obj3 = this.A00;
            C43764Kkm c43764KkmA00 = C43764Kkm.A00(c120955my, obj3, irn3, 7);
            C43764Kkm c43764KkmA002 = C43764Kkm.A00(c120955my, obj3, irn3, 8);
            String strA08 = AbstractC480029j.A08(c120955my, 2132026358);
            String strA082 = AbstractC480029j.A08(c120955my, 2132026357);
            String strA083 = AbstractC480029j.A08(c120955my, 2132026356);
            AbstractC480029j.A08(c120955my, 2132026355);
            EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A1i;
            C24750yX.A0G(c43750KkYA00, zA0Q ? 1 : 0);
            INN inn2 = new INN();
            inn2.A05 = c43750KkYA00;
            inn2.A04 = c43764KkmA00;
            inn2.A06 = c43764KkmA002;
            inn2.A02 = strA08;
            inn2.A03 = strA082;
            inn2.A01 = strA083;
            inn2.A00 = enumC40032Iyw;
            inn = inn2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return inn;
    }
}
