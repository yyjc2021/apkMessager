package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Exu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32034Exu extends AbstractC63432tz {
    public static final MigColorScheme A05 = LightColorScheme.A00();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52082Sn A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Fu7 A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    public C32034Exu() {
        super("SwitchAccountsComponent");
        this.A03 = A05;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        c41681s6.A0I();
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A04;
        C52082Sn c52082Sn = this.A01;
        MigColorScheme migColorScheme = this.A03;
        AbstractC22361AkM.A0y(3, fbUserSession, immutableList, c52082Sn);
        C24750yX.A0G(migColorScheme, 7);
        int size = View.MeasureSpec.getSize(i2);
        EnumC45451zD.A06.A00();
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A1F(size);
        C26u c26uA002 = C26D.A00(c41681s6);
        c26uA002.A0K();
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        c2SdA05.A2a(true);
        c2SdA05.A2X(c52082Sn);
        c2SdA05.A0K();
        c2SdA05.A0L();
        AbstractC22352AkD.A1I(c41681s6);
        C25590Bz4 c25590Bz4 = new C25590Bz4();
        c25590Bz4.A00 = fbUserSession;
        List listA0t = c25590Bz4.A01;
        if (listA0t == Collections.EMPTY_LIST) {
            listA0t = AnonymousClass001.A0t();
            c25590Bz4.A01 = listA0t;
        }
        listA0t.add(immutableList);
        c2SdA05.A2W(c25590Bz4);
        AbstractC22355AkG.A1C(c26uA002, c26uA00, c2SdA05.A2N());
        return c26uA00.A00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        Fu7 fu7;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1925812722 && (fu7 = ((C32034Exu) c89744Gn.A00.A01).A02) != null) {
            C19p c19pA0L = AbstractC165627oS.A0L();
            F4O f4o = fu7.A00;
            FbUserSession fbUserSessionA05 = c19pA0L.A05(f4o);
            CallerContext callerContext = F4O.A14;
            ((NPK) C273418w.A0D(f4o.A0S)).A0D(EnumC46611MHt.A3Y, "");
            Integer num = C0RG.A01;
            ((C3LI) C273418w.A0D(f4o.A0e)).A01(num);
            Context context = f4o.getContext();
            if (context != null) {
                F4O.A01(f4o).A05(context, fbUserSessionA05, num, "", "", false, false);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32062EyM();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C32062EyM c32062EyM = (C32062EyM) abstractC64162vT;
        Object objA05 = AbstractC272018e.A05(132362);
        if (objA05 != null) {
            c32062EyM.A00 = (C47919MqU) objA05;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A00, this.A01, this.A04, this.A02, C18N.A0g()};
    }
}
