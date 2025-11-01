package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.common.dextricks.StringTreeSet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.DlN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29018DlN extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1438$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29018DlN(LifecycleOwner lifecycleOwner, C23154Ay6 c23154Ay6, String str, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, int i, long j, boolean z) {
        super(2, interfaceC09350Kg);
        this.f1438$t = i;
        this.A03 = c23154Ay6;
        this.A00 = j;
        this.A01 = lifecycleOwner;
        this.A02 = function1;
        this.A05 = z;
        this.A04 = str;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i = this.f1438$t;
        C23154Ay6 c23154Ay6 = (C23154Ay6) this.A03;
        long j = this.A00;
        return new C29018DlN((LifecycleOwner) this.A01, c23154Ay6, this.A04, interfaceC09350Kg, (Function1) this.A02, AbstractC22358AkJ.A1Z(i) ? 1 : 0, j, this.A05);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29018DlN) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        Object value;
        C25864CHk c25864CHk;
        Context context;
        C0DK c0dkA0H;
        int i = this.f1438$t;
        C0AX.A01(obj);
        C23154Ay6 c23154Ay6 = (C23154Ay6) this.A03;
        if (i != 0) {
            long j = this.A00;
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.A01;
            Function1 function1 = (Function1) this.A02;
            boolean z = this.A05;
            String str = this.A04;
            long j2 = C23154Ay6.A0k;
            C27479Cvo c27479Cvo = c23154Ay6.A0F;
            if (c27479Cvo != null) {
                c27479Cvo.A00((short) 3);
            }
            C0WC c0wc = c23154Ay6.A0V;
            do {
                value = c0wc.getValue();
                Integer num = C0RG.A00;
                C24750yX.A0G(num, 1);
                c25864CHk = new C25864CHk();
                c25864CHk.A00 = num;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                context = c23154Ay6.A00;
                c0dkA0H = AbstractC165637oT.A0H(context);
                c0dkA0H.A03(context.getString(2132029140));
                c0dkA0H.A03(" ");
                c0dkA0H.A05(new C23036Avp(lifecycleOwner, c23154Ay6, str, function1, j, z), 33);
            } while (!c0wc.AH4(value, C22606AoP.A00(null, null, null, null, null, null, c25864CHk, null, null, (C22606AoP) value, null, null, null, AbstractC22359AkK.A0C(c0dkA0H, context.getString(2132029139)), null, null, null, null, null, null, 0, -49, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false)));
        } else {
            c23154Ay6.A07((LifecycleOwner) this.A01, (Function1) this.A02);
        }
        return C0Es.A00;
    }
}
