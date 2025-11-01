package p000X;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.BxC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25474BxC extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;
    public C52052Sj A04;
    public C52052Sj A05;
    public C52052Sj A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC26052CPv A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0A;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "inputFilter")
    public List A0B;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "textWatcher")
    public List A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;
    public static final CharSequence A0G = "";
    public static final CharSequence A0F = "";
    public static final List A0I = Collections.emptyList();
    public static final List A0H = Collections.emptyList();

    public C25474BxC() {
        super("MigLegacyTextInput");
        this.A09 = "";
        this.A00 = 0;
        this.A0A = "";
        this.A0B = A0I;
        this.A01 = 1;
        this.A02 = Integer.MAX_VALUE;
        this.A0D = false;
        this.A0C = A0H;
    }

    public static C24047BYu A05(C41681s6 c41681s6) {
        C25474BxC c25474BxC = new C25474BxC();
        C24047BYu c24047BYu = new C24047BYu(c25474BxC, c41681s6, 0, 0);
        c24047BYu.A03 = new String[]{"colorScheme", "fbUserSession", "listener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c24047BYu.A02 = bitSetA1D;
        c24047BYu.A01 = c25474BxC;
        c24047BYu.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24047BYu;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 378110312:
                C27484Cvt c27484Cvt = (C27484Cvt) obj;
                C4AQ c4aq = c89744Gn.A00.A01;
                EditText editText = c27484Cvt.A00;
                String str = c27484Cvt.A01;
                AbstractC26052CPv abstractC26052CPv = ((C25474BxC) c4aq).A07;
                if (abstractC26052CPv instanceof C9x) {
                    C9x c9x = (C9x) abstractC26052CPv;
                    C24750yX.A0G(str, 1);
                    boolean z = c9x.A03;
                    if (z != (c9x.A04 ? true : !AnonymousClass001.A1O(str.length()))) {
                        C41681s6 c41681s6 = c9x.A01;
                        boolean z2 = !z;
                        if (c41681s6.A02 != null) {
                            c41681s6.A0S(AbstractC22360AkL.A0S(Boolean.valueOf(z2)), "updateState:PollListItemTextInput.updateDeleteButtonVisibility");
                        }
                    }
                    c9x.A02.CZF(c9x.A00, str);
                    return null;
                }
                if (abstractC26052CPv instanceof C9w) {
                    C9w c9w = (C9w) abstractC26052CPv;
                    if (str != null && str.length() == 6) {
                        C118825ig c118825ig = c9w.A00;
                        InputMethodManager inputMethodManager = (InputMethodManager) c118825ig.A00.getSystemService("input_method");
                        if (inputMethodManager != null && inputMethodManager.isAcceptingText()) {
                            AbstractC22359AkK.A1A(editText, inputMethodManager);
                        }
                        AbstractC22353AkE.A1S(c9w.A01, c118825ig, AbstractC22355AkG.A0k(str), c9w.A02);
                        return null;
                    }
                } else {
                    C9v c9v = (C9v) abstractC26052CPv;
                    HTZ htz = c9v.A01;
                    InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(40);
                    if (interfaceC44543KyPAnO != null) {
                        C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(htz);
                        c36443HSzA0k.A03(str);
                        AbstractC36766Hcw.A01(htz, c9v.A00, c36443HSzA0k.A01(), interfaceC44543KyPAnO);
                        return null;
                    }
                }
                return null;
            case 744738225:
                C80A c80a = (C80A) obj;
                C4AQ c4aq2 = c89744Gn.A00.A01;
                InputConnection inputConnection = c80a.A01;
                EditorInfo editorInfo = c80a.A00;
                if (((C25474BxC) c4aq2).A07 instanceof C9x) {
                    C24750yX.A0I(inputConnection, editorInfo);
                    editorInfo.imeOptions &= -1073741825;
                }
                return inputConnection;
            case 1243517496:
                C4AQ c4aq3 = c89744Gn.A00.A01;
                int i = ((JRT) obj).A00;
                AbstractC26052CPv abstractC26052CPv2 = ((C25474BxC) c4aq3).A07;
                if (abstractC26052CPv2 instanceof C9x) {
                    C9x c9x2 = (C9x) abstractC26052CPv2;
                    if (i == 5) {
                        c9x2.A02.C92();
                    }
                }
                return false;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Drawable drawableA00;
        MigColorScheme migColorScheme = this.A08;
        CharSequence charSequence = this.A0A;
        CharSequence charSequence2 = this.A09;
        boolean z = this.A0D;
        int i = this.A02;
        int i2 = this.A00;
        int i3 = this.A01;
        List list = this.A0B;
        boolean z2 = this.A0E;
        List list2 = this.A0C;
        C169057vI c169057vIA05 = C169037vG.A05(c41681s6, 0);
        c169057vIA05.A29("MigLegacyTextInput");
        c169057vIA05.A2Y(charSequence);
        c169057vIA05.A01.A0h = true;
        c169057vIA05.A2M(true);
        c169057vIA05.A2X(charSequence2);
        C169037vG c169037vG = c169057vIA05.A01;
        c169037vG.A02 = i2;
        c169037vG.A04 = i3;
        if (z2) {
            drawableA00 = AbstractC22352AkD.A06(0);
        } else {
            int[] iArr = {R.attr.background};
            Context context = c41681s6.A0C;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, iArr, R.attr.editTextStyle, 0);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
            drawableA00 = C45801zo.A00(context.getResources(), drawable, migColorScheme.B7P());
        }
        c169057vIA05.A01.A0D = drawableA00;
        C1282762f c1282762f = new C1282762f();
        c1282762f.A01(migColorScheme.B5o());
        c1282762f.A00.put(-16842910, migColorScheme.Ak8());
        c169057vIA05.A2S(c1282762f.A00());
        c169057vIA05.A2P(C2IH.A07.textSizeSp);
        C1282762f c1282762f2 = new C1282762f();
        c1282762f2.A01(migColorScheme.B7S());
        c1282762f2.A00.put(-16842910, migColorScheme.Ak8());
        c169057vIA05.A2T(c1282762f2.A00());
        c169057vIA05.A01.A0i = z;
        c169057vIA05.A2R(i);
        c169057vIA05.A2W(c41681s6.A07(C25474BxC.class, "MigLegacyTextInput"));
        c169057vIA05.A01.A0I = c41681s6.A0E(C25474BxC.class, "MigLegacyTextInput", 1243517496);
        c169057vIA05.A01.A0J = c41681s6.A0E(C25474BxC.class, "MigLegacyTextInput", 744738225);
        c169057vIA05.A2Z(list);
        c169057vIA05.A2a(list2);
        return c169057vIA05.A2O();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        C52052Sj eventTrigger;
        Ca5 ca5;
        C52052Sj eventTrigger2;
        int i = c52052Sj.A02;
        if (i == -2123984858) {
            eventTrigger = C1GB.getEventTrigger(c52052Sj.A00, 1008096338, "MigLegacyTextInput");
            if (eventTrigger == null) {
                return null;
            }
            ca5 = new Ca5();
        } else {
            if (i != -1866257038) {
                if (i != -94520834 || (eventTrigger2 = C1GB.getEventTrigger(c52052Sj.A00, -430503342, "MigLegacyTextInput")) == null) {
                    return null;
                }
                return AbstractC22361AkM.A0m(eventTrigger2);
            }
            C41681s6 c41681s6 = c52052Sj.A00;
            CharSequence charSequence = ((AnonymousClass815) obj).A00;
            eventTrigger = C1GB.getEventTrigger(c41681s6, 2092727750, "MigLegacyTextInput");
            if (eventTrigger == null) {
                return null;
            }
            AnonymousClass815 anonymousClass815 = new AnonymousClass815();
            anonymousClass815.A00 = charSequence;
            ca5 = anonymousClass815;
        }
        AbstractC165617oR.A1N(eventTrigger, ca5);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        AbstractC22358AkJ.A1G(c41681s6, this.A04, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A06, this, c44501xT);
        C52052Sj c52052Sj = this.A05;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A08, this.A03, this.A09, Integer.valueOf(this.A00), this.A0A, this.A0B, Integer.valueOf(this.A01), AnonymousClass001.A0K(), this.A07, Integer.valueOf(this.A02), Boolean.valueOf(this.A0D), this.A0C, Boolean.valueOf(this.A0E)};
    }
}
