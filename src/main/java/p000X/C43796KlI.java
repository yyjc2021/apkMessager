package p000X;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.MovementMethod;
import com.facebook.common.dextricks.StringTreeSet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KlI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43796KlI extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2599$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43796KlI(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        super(1);
        this.f2599$t = i2;
        this.A06 = obj;
        this.A07 = obj2;
        this.A03 = obj3;
        this.A05 = obj4;
        this.A04 = obj5;
        this.A01 = obj6;
        this.A00 = i;
        this.A02 = obj7;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.f2599$t != 0) {
            CharSequence charSequence = (CharSequence) obj;
            C24750yX.A0G(charSequence, 0);
            C6TD c6td = (C6TD) this.A07;
            C41681s6 c41681s6 = (C41681s6) this.A01;
            C181488gO c181488gO = (C181488gO) this.A02;
            return C6TD.A02(c41681s6, (InterfaceC187048r6) this.A06, (C178368a2) this.A03, c6td, c181488gO, (InterfaceC163777l0) this.A04, (C28u) this.A05, charSequence, this.A00);
        }
        C49412Fr c49412Fr = (C49412Fr) obj;
        C24750yX.A0G(c49412Fr, 0);
        C49352Fl c49352Fl = (C49352Fl) this.A06;
        C38596IRn c38596IRn = (C38596IRn) this.A07;
        boolean z = c38596IRn.A0Y;
        c49352Fl.A00 = z;
        C2JG c2jg = (C2JG) this.A03;
        C2JG c2jg2 = (C2JG) this.A05;
        C2JG c2jg3 = (C2JG) this.A04;
        C2JG c2jg4 = (C2JG) this.A01;
        try {
            c49412Fr.A00 = C0CQ.A02("text-input-controller", StringTreeSet.OFFSET_BASE_ENCODING);
            c49412Fr.A02(new E4C(1, c2jg2, c38596IRn, c2jg, c2jg4, c2jg3), new Object[]{c38596IRn.A0J, c2jg.A00(), c2jg2.A00(), c2jg3.A00(), c2jg4.A00()});
            c49412Fr.A00 = null;
            int i = this.A00;
            C2JG c2jg5 = (C2JG) this.A02;
            try {
                c49412Fr.A00 = C0CQ.A02("text-input-equivalent-mount", StringTreeSet.OFFSET_BASE_ENCODING);
                Object[] objArr = new Object[35];
                Object objA00 = c2jg4.A00();
                CharSequence charSequence2 = c38596IRn.A0L;
                CharSequence charSequence3 = c38596IRn.A0K;
                Float fA0o = AbstractC22355AkG.A0o();
                Integer numValueOf = Integer.valueOf(c38596IRn.A08);
                ColorStateList colorStateList = c38596IRn.A0C;
                ColorStateList colorStateList2 = c38596IRn.A0B;
                Integer numValueOf2 = Integer.valueOf(i);
                Integer numValueOf3 = Integer.valueOf(c38596IRn.A0A);
                Typeface typeface = c38596IRn.A0D;
                C40297J8s c40297J8s = new C40297J8s();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Integer numValueOf4 = Integer.valueOf(c38596IRn.A09);
                Integer numValueOf5 = Integer.valueOf(c38596IRn.A01);
                Boolean boolValueOf = Boolean.valueOf(c38596IRn.A0X);
                Boolean boolValueOf2 = Boolean.valueOf(c38596IRn.A0V);
                Integer numValueOf6 = Integer.valueOf(c38596IRn.A04);
                Integer numValueOf7 = Integer.valueOf(c38596IRn.A07);
                Integer numValueOf8 = Integer.valueOf(c38596IRn.A02);
                String str = c38596IRn.A0M;
                List list = c38596IRn.A0N;
                J80 j80 = new J80();
                j80.A00 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                TextUtils.TruncateAt truncateAt = c38596IRn.A0F;
                boolean z2 = c38596IRn.A0Z;
                Boolean boolValueOf3 = Boolean.valueOf(z2);
                int i2 = c38596IRn.A06;
                int i3 = c38596IRn.A05;
                J8O j8o = new J8O();
                j8o.A01 = i2;
                j8o.A00 = i3;
                j8o.A02 = z2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                System.arraycopy(new Object[]{objA00, charSequence2, charSequence3, fA0o, fA0o, fA0o, numValueOf, colorStateList, colorStateList2, numValueOf2, numValueOf3, typeface, c40297J8s, numValueOf4, numValueOf5, boolValueOf, boolValueOf2, numValueOf6, numValueOf7, null, numValueOf8, str, j80, truncateAt, boolValueOf3, j8o, Integer.valueOf(c38596IRn.A00)}, 0, objArr, 0, 27);
                MovementMethod movementMethod = c38596IRn.A0G;
                Object objA002 = c2jg5.A00();
                Object objA003 = c2jg.A00();
                Object objA004 = c2jg2.A00();
                Object objA005 = c2jg3.A00();
                Drawable drawable = c38596IRn.A0E;
                C40279J7z c40279J7z = new C40279J7z();
                c40279J7z.A00 = drawable;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                System.arraycopy(new Object[]{movementMethod, null, objA002, objA003, objA004, objA005, c40279J7z, Boolean.valueOf(z)}, 0, objArr, 27, 8);
                c49412Fr.A02(new C44003Koy(c2jg5, c38596IRn, c2jg, c2jg2, c2jg3, i, 0), objArr);
                c49412Fr.A00 = null;
                c49412Fr.A00 = C0CQ.A02("text-input-equivalent-bind", StringTreeSet.OFFSET_BASE_ENCODING);
                c49412Fr.A02(new C22608AoS(2, c49352Fl, c38596IRn, c2jg4), new Object[]{AnonymousClass001.A0S()});
                c49412Fr.A00 = null;
                return C0Es.A00;
            } finally {
            }
        } finally {
        }
    }
}
