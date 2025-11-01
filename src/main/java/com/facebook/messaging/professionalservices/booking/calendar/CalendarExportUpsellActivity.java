package com.facebook.messaging.professionalservices.booking.calendar;

import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165617oR;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC28041Cc;
import p000X.AbstractC36434HSp;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC40404JCv;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC47418Mhn;
import p000X.AbstractC47624MlT;
import p000X.AbstractC47626MlV;
import p000X.AbstractC48406N3h;
import p000X.AbstractC62122ri;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.AnonymousClass067;
import p000X.C02P;
import p000X.C06A;
import p000X.C06T;
import p000X.C0M4;
import p000X.C10E;
import p000X.C18N;
import p000X.C18O;
import p000X.C1O9;
import p000X.C1OB;
import p000X.C1ZW;
import p000X.C29051Hk;
import p000X.C33511cA;
import p000X.C34941f0;
import p000X.C34951f2;
import p000X.C37819Hy1;
import p000X.C41804Jnv;
import p000X.C45061LNe;
import p000X.C45638LhY;
import p000X.C46490M8e;
import p000X.C46495M8k;
import p000X.C48358Mzw;
import p000X.C48651NEp;
import p000X.C4H9;
import p000X.C58462jc;
import p000X.C5LB;
import p000X.C64352vo;
import p000X.C84793wt;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.DialogC37024HhJ;
import p000X.DialogInterfaceOnClickListenerC48749NQv;
import p000X.ECF;
import p000X.ECH;
import p000X.EnumC39978Ixz;
import p000X.InterfaceC880048b;
import p000X.InterfaceC881648u;
import p000X.JXT;
import p000X.K1P;
import p000X.L7H;
import p000X.L7I;
import p000X.LWn;
import p000X.M8F;
import p000X.NCL;
import p000X.NDC;
import p000X.NKI;
import p000X.NQZ;
import p000X.NRR;
import p000X.O28;
import p000X.O2C;
import p000X.O2F;
import p000X.O2H;
import p000X.O2L;
import p000X.OYH;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class CalendarExportUpsellActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public C58462jc A01;
    public C58462jc A02;
    public C0M4 A03;
    public NCL A04;
    public C48651NEp A05;
    public L7H A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public int A0B;
    public C02P A0C;
    public DialogC37024HhJ A0D;
    public boolean A0E;
    public final C0M4 A0F = AbstractC36439HSu.A0Q();
    public final C0M4 A0G = AbstractC44814L6t.A0G();
    public final C4H9 A0H = new O28(this);

    public static void A1A(CalendarExportUpsellActivity calendarExportUpsellActivity) {
        A1E(calendarExportUpsellActivity, true);
        C64352vo c64352voA00 = C64352vo.A00(71);
        c64352voA00.A0A(calendarExportUpsellActivity.A07, AbstractC76793hO.A00(389));
        FbUserSession fbUserSession = calendarExportUpsellActivity.A00;
        AnonymousClass066.A00(fbUserSession);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C84793wt c84793wtA0e = AbstractC36438HSt.A0e(c64352voA00);
        c84793wtA0e.A0F(false);
        c84793wtA0e.A03.A01 = RequestPriority.INTERACTIVE;
        AbstractC93734aB.A1N(c84793wtA0e, 740420216588428L);
        AbstractC36439HSu.A0b(calendarExportUpsellActivity.A0G).A04(LWn.A00(calendarExportUpsellActivity, 9), c1obA02.A03(c84793wtA0e), "fetch_appointment_export_detail");
    }

    public static void A1B(CalendarExportUpsellActivity calendarExportUpsellActivity) {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.A00;
        if (AbstractC44810L6p.A00(calendarExportUpsellActivity, googleApiAvailability) != 0) {
            AbstractC165617oR.A1T(ECF.A10(calendarExportUpsellActivity.A03), 2132030065);
            A1D(calendarExportUpsellActivity, 7);
            return;
        }
        String strA0t = calendarExportUpsellActivity.A02.A0t(-2115151196);
        GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.A0C;
        C1ZW.A02(googleSignInOptions);
        HashSet hashSetA0y = C18N.A0y(googleSignInOptions.A08);
        boolean z = googleSignInOptions.A05;
        String str = googleSignInOptions.A01;
        Account account = googleSignInOptions.A00;
        String str2 = googleSignInOptions.A02;
        ArrayList arrayList = googleSignInOptions.A04;
        HashMap mapA0w = AnonymousClass001.A0w();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable = (GoogleSignInOptionsExtensionParcelable) it.next();
                mapA0w.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.A01), googleSignInOptionsExtensionParcelable);
            }
        }
        String str3 = googleSignInOptions.A03;
        hashSetA0y.add(GoogleSignInOptions.A0E);
        hashSetA0y.add(new Scope(calendarExportUpsellActivity.A02.A0t(172753908)));
        hashSetA0y.addAll(Arrays.asList(new Scope[0]));
        C1ZW.A04(strA0t);
        boolean z2 = true;
        if (str != null && !str.equals(strA0t)) {
            z2 = false;
        }
        C1ZW.A08(z2, "two different server client ids provided");
        GoogleSignInOptions googleSignInOptionsA00 = AbstractC47418Mhn.A00(account, strA0t, str2, str3, mapA0w, hashSetA0y, true, true, z);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        HashSet hashSetA0x2 = AnonymousClass001.A0x();
        C06A c06aA0E = ECF.A0E(0);
        C06A c06aA0E2 = ECF.A0E(0);
        L7I l7i = AbstractC47626MlV.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Looper mainLooper = calendarExportUpsellActivity.getMainLooper();
        calendarExportUpsellActivity.getPackageName();
        String strA0Y = AnonymousClass001.A0Y(calendarExportUpsellActivity);
        O2F o2f = new O2F(calendarExportUpsellActivity);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C33511cA c33511cA = AbstractC47624MlT.A02;
        C1ZW.A03(c33511cA, "Api must not be null");
        C1ZW.A03(googleSignInOptionsA00, "Null options are not permitted for this Api");
        AbstractC44815L6u.A1J(c33511cA, googleSignInOptionsA00, c06aA0E2, hashSetA0x2, hashSetA0x);
        C1ZW.A08(!c06aA0E2.isEmpty(), "must call addApi() to add at least one API");
        C34941f0 c34941f0 = C34941f0.A00;
        Object obj = AbstractC47626MlV.A04;
        if (c06aA0E2.containsKey(obj)) {
            c34941f0 = (C34941f0) c06aA0E2.get(obj);
        }
        C33511cA c33511cA2 = null;
        C34951f2 c34951f2 = new C34951f2(c34941f0, strA0Y, c06aA0E, hashSetA0x);
        Map map = c34951f2.A03;
        C06A c06aA0E3 = ECF.A0E(0);
        C06A c06aA0E4 = ECF.A0E(0);
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        Iterator itA0v = C18O.A0v(c06aA0E2);
        while (itA0v.hasNext()) {
            C33511cA c33511cA3 = (C33511cA) itA0v.next();
            Object obj2 = c06aA0E2.get(c33511cA3);
            boolean zA1S = AnonymousClass001.A1S(map.get(c33511cA3));
            C18N.A1O(c33511cA3, zA1S, c06aA0E3);
            O2C o2c = new O2C();
            o2c.A00 = c33511cA3;
            o2c.A02 = zA1S;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t3.add(o2c);
            L7I l7i2 = c33511cA3.A00;
            C1ZW.A02(l7i2);
            InterfaceC880048b interfaceC880048bA01 = l7i2.A01(calendarExportUpsellActivity, mainLooper, o2c, o2c, c34951f2, obj2);
            c06aA0E4.put(c33511cA3.A01, interfaceC880048bA01);
            if (interfaceC880048bA01.Cjk()) {
                if (c33511cA2 != null) {
                    throw C18O.A0X(c33511cA3.A02, " cannot be used with ", c33511cA2.A02);
                }
                c33511cA2 = c33511cA3;
            }
        }
        if (c33511cA2 != null) {
            Object[] objArr = {c33511cA2.A02};
            if (!hashSetA0x.equals(hashSetA0x2)) {
                throw AnonymousClass001.A0P(String.format("Must not set scopes in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead.", objArr));
            }
        }
        boolean zCrm = false;
        int i = 0;
        for (InterfaceC880048b interfaceC880048b : c06aA0E4.values()) {
            zCrm |= interfaceC880048b.Crm();
            i |= interfaceC880048b.Cjk() ? 1 : 0;
        }
        int iA00 = zCrm ? ECH.A00(i) : 3;
        M8F m8fA00 = NRR.A00(calendarExportUpsellActivity, mainLooper, googleApiAvailability);
        m8fA00.A00 = 0;
        m8fA00.A0E = Integer.valueOf(iA00);
        m8fA00.A0H = c06aA0E3;
        m8fA00.A0G = c06aA0E4;
        m8fA00.A0F = arrayListA0t3;
        m8fA00.A0A = new NDC();
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            m8fA00.A0D.A01((C4H9) it2.next());
        }
        Iterator it3 = arrayListA0t2.iterator();
        while (it3.hasNext()) {
            m8fA00.A0D.A02((InterfaceC881648u) it3.next());
        }
        m8fA00.A0B = c34951f2;
        m8fA00.A05 = l7i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Set set = L7H.A00;
        synchronized (set) {
            set.add(m8fA00);
        }
        OYH oyhA01 = AbstractC48406N3h.A01(calendarExportUpsellActivity);
        C46490M8e c46490M8e = (C46490M8e) oyhA01.AdR(C46490M8e.class, "AutoManageHelper");
        if (c46490M8e == null) {
            c46490M8e = new C46490M8e(googleApiAvailability, oyhA01);
            c46490M8e.A00 = AbstractC36435HSq.A0f();
            ((AbstractC48406N3h) c46490M8e).A00.A5U(c46490M8e, "AutoManageHelper");
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        SparseArray sparseArray = c46490M8e.A00;
        C1ZW.A09(AbstractC93754aD.A1S(sparseArray.indexOfKey(0)), AbstractC10760Rg.A0V("Already managing a GoogleApiClient with id ", 0));
        Object obj3 = c46490M8e.A01.get();
        String.valueOf(obj3);
        O2H o2h = new O2H(o2f, m8fA00, c46490M8e);
        m8fA00.A0D.A02(o2h);
        sparseArray.put(0, o2h);
        if (c46490M8e.A03 && obj3 == null) {
            m8fA00.toString();
            m8fA00.A07();
        }
        calendarExportUpsellActivity.A06 = m8fA00;
        if (calendarExportUpsellActivity.A0E) {
            m8fA00.A0D.A01(calendarExportUpsellActivity.A0H);
            return;
        }
        C10E c10eA0n = AbstractC44812L6r.A0n(calendarExportUpsellActivity.A0F);
        L7H l7h = calendarExportUpsellActivity.A06;
        c10eA0n.A0A(calendarExportUpsellActivity, NKI.A00(l7h.A02(), ((C46495M8k) l7h.A04(AbstractC47624MlT.A01)).A00), 1);
    }

    public static void A1C(CalendarExportUpsellActivity calendarExportUpsellActivity) {
        AbstractC165617oR.A1T(ECF.A10(calendarExportUpsellActivity.A03), 2132023194);
        A1D(calendarExportUpsellActivity, 7);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A1D(CalendarExportUpsellActivity calendarExportUpsellActivity, int i) {
        int i2;
        int iA00;
        JXT jxt;
        Context context;
        int i3;
        int i4;
        if (1 != i) {
            if (3 != i) {
                if (4 != i) {
                    if (5 != i) {
                        if (6 != i) {
                            if (8 == i) {
                                i2 = 0;
                                calendarExportUpsellActivity.setResult(i2);
                                calendarExportUpsellActivity.finish();
                                return;
                            } else if (7 != i) {
                                return;
                            }
                        } else if (AbstractC44810L6p.A1U(calendarExportUpsellActivity.A07)) {
                        }
                        i2 = -1;
                        calendarExportUpsellActivity.setResult(i2);
                        calendarExportUpsellActivity.finish();
                        return;
                    }
                    iA00 = DialogC37024HhJ.A00(calendarExportUpsellActivity, 0);
                    jxt = new JXT(new ContextThemeWrapper(calendarExportUpsellActivity, DialogC37024HhJ.A00(calendarExportUpsellActivity, iA00)));
                    jxt.A0H = false;
                    View viewA06 = AbstractC44810L6p.A06(LayoutInflater.from(calendarExportUpsellActivity), C01932._name_removed__res_0x7f1e01a1);
                    AbstractC36435HSq.A0k(viewA06, R.id._name_removed__res_0x7f0b06ae).setImageResource(C01892.save_to_phone_calendar);
                    jxt.A08 = viewA06;
                    C58462jc c58462jc = calendarExportUpsellActivity.A02;
                    jxt.A0G = c58462jc.A0t(1925420494);
                    jxt.A0C = c58462jc.A0t(-215515284);
                    DialogInterfaceOnClickListenerC48749NQv dialogInterfaceOnClickListenerC48749NQvA01 = DialogInterfaceOnClickListenerC48749NQv.A01(calendarExportUpsellActivity, 31);
                    context = jxt.A0M;
                    jxt.A0F = context.getText(2132030063);
                    jxt.A05 = dialogInterfaceOnClickListenerC48749NQvA01;
                    i3 = 2132021593;
                    i4 = 30;
                }
                A1B(calendarExportUpsellActivity);
            }
            iA00 = DialogC37024HhJ.A00(calendarExportUpsellActivity, 0);
            jxt = new JXT(new ContextThemeWrapper(calendarExportUpsellActivity, DialogC37024HhJ.A00(calendarExportUpsellActivity, iA00)));
            jxt.A0H = false;
            View viewA062 = AbstractC44810L6p.A06(LayoutInflater.from(calendarExportUpsellActivity), C01932._name_removed__res_0x7f1e01a1);
            AbstractC36435HSq.A0k(viewA062, R.id._name_removed__res_0x7f0b06ae).setImageResource(C01892.google_calendar_sync);
            jxt.A08 = viewA062;
            C58462jc c58462jc2 = calendarExportUpsellActivity.A02;
            jxt.A0G = c58462jc2.A0t(1444651420);
            jxt.A0C = c58462jc2.A0t(1708638686);
            DialogInterfaceOnClickListenerC48749NQv dialogInterfaceOnClickListenerC48749NQvA012 = DialogInterfaceOnClickListenerC48749NQv.A01(calendarExportUpsellActivity, 29);
            context = jxt.A0M;
            jxt.A0F = context.getText(2132023190);
            jxt.A05 = dialogInterfaceOnClickListenerC48749NQvA012;
            i3 = 2132023211;
            i4 = 28;
            DialogInterfaceOnClickListenerC48749NQv dialogInterfaceOnClickListenerC48749NQvA013 = DialogInterfaceOnClickListenerC48749NQv.A01(calendarExportUpsellActivity, i4);
            jxt.A0D = context.getText(i3);
            jxt.A02 = dialogInterfaceOnClickListenerC48749NQvA013;
            AbstractC40404JCv.A00(jxt, iA00).show();
            return;
        }
        if (!AbstractC44810L6p.A1U(calendarExportUpsellActivity.A08)) {
            int i5 = calendarExportUpsellActivity.A0B;
            if (i5 != 0) {
                if (i5 != 10) {
                    if (i5 == 6) {
                        A1A(calendarExportUpsellActivity);
                        return;
                    } else {
                        A1C(calendarExportUpsellActivity);
                        return;
                    }
                }
                if (AbstractC44810L6p.A1U(calendarExportUpsellActivity.A07)) {
                    View viewA063 = AbstractC44810L6p.A06(LayoutInflater.from(calendarExportUpsellActivity), C01932._name_removed__res_0x7f1e0063);
                    CompoundButton compoundButton = (CompoundButton) viewA063.findViewById(R.id._name_removed__res_0x7f0b00ff);
                    TextView textViewA0D = ECF.A0D(viewA063, R.id._name_removed__res_0x7f0b0101);
                    compoundButton.setOnCheckedChangeListener(new K1P(calendarExportUpsellActivity, viewA063.findViewById(R.id._name_removed__res_0x7f0b0100), 1));
                    compoundButton.setChecked(true);
                    textViewA0D.setText(calendarExportUpsellActivity.A02.A0t(307217449));
                    iA00 = DialogC37024HhJ.A00(calendarExportUpsellActivity, 0);
                    jxt = new JXT(new ContextThemeWrapper(calendarExportUpsellActivity, DialogC37024HhJ.A00(calendarExportUpsellActivity, iA00)));
                    jxt.A0H = false;
                    View viewA064 = AbstractC44810L6p.A06(LayoutInflater.from(calendarExportUpsellActivity), C01932._name_removed__res_0x7f1e01a1);
                    AbstractC36435HSq.A0k(viewA064, R.id._name_removed__res_0x7f0b06ae).setImageResource(C01892.green_check_circle);
                    jxt.A08 = viewA064;
                    jxt.A09 = viewA063;
                    C58462jc c58462jc3 = calendarExportUpsellActivity.A02;
                    jxt.A0G = c58462jc3.A0t(-1221270899);
                    jxt.A0C = c58462jc3.A0t(1198242178);
                    NQZ nqz = new NQZ(compoundButton, calendarExportUpsellActivity, 2);
                    jxt.A0F = jxt.A0M.getText(2132021608);
                    jxt.A05 = nqz;
                    AbstractC40404JCv.A00(jxt, iA00).show();
                    return;
                }
                i2 = -1;
                calendarExportUpsellActivity.setResult(i2);
                calendarExportUpsellActivity.finish();
                return;
            }
            iA00 = DialogC37024HhJ.A00(calendarExportUpsellActivity, 0);
            jxt = new JXT(new ContextThemeWrapper(calendarExportUpsellActivity, DialogC37024HhJ.A00(calendarExportUpsellActivity, iA00)));
            jxt.A0H = false;
            View viewA0622 = AbstractC44810L6p.A06(LayoutInflater.from(calendarExportUpsellActivity), C01932._name_removed__res_0x7f1e01a1);
            AbstractC36435HSq.A0k(viewA0622, R.id._name_removed__res_0x7f0b06ae).setImageResource(C01892.google_calendar_sync);
            jxt.A08 = viewA0622;
            C58462jc c58462jc22 = calendarExportUpsellActivity.A02;
            jxt.A0G = c58462jc22.A0t(1444651420);
            jxt.A0C = c58462jc22.A0t(1708638686);
            DialogInterfaceOnClickListenerC48749NQv dialogInterfaceOnClickListenerC48749NQvA0122 = DialogInterfaceOnClickListenerC48749NQv.A01(calendarExportUpsellActivity, 29);
            context = jxt.A0M;
            jxt.A0F = context.getText(2132023190);
            jxt.A05 = dialogInterfaceOnClickListenerC48749NQvA0122;
            i3 = 2132023211;
            i4 = 28;
            DialogInterfaceOnClickListenerC48749NQv dialogInterfaceOnClickListenerC48749NQvA0132 = DialogInterfaceOnClickListenerC48749NQv.A01(calendarExportUpsellActivity, i4);
            jxt.A0D = context.getText(i3);
            jxt.A02 = dialogInterfaceOnClickListenerC48749NQvA0132;
            AbstractC40404JCv.A00(jxt, iA00).show();
            return;
        }
        A1B(calendarExportUpsellActivity);
    }

    public static void A1E(CalendarExportUpsellActivity calendarExportUpsellActivity, boolean z) {
        DialogC37024HhJ dialogC37024HhJ = calendarExportUpsellActivity.A0D;
        if (dialogC37024HhJ != null) {
            dialogC37024HhJ.dismiss();
        }
        if (z) {
            DialogC37024HhJ dialogC37024HhJA00 = calendarExportUpsellActivity.A0D;
            if (dialogC37024HhJA00 == null) {
                View viewA06 = AbstractC44810L6p.A06(LayoutInflater.from(calendarExportUpsellActivity), C01932._name_removed__res_0x7f1e07e0);
                C41804Jnv c41804Jnv = new C41804Jnv(calendarExportUpsellActivity, C01942._name_removed__res_0x7f1f00e7);
                c41804Jnv.A09(viewA06);
                dialogC37024HhJA00 = c41804Jnv.A00();
                calendarExportUpsellActivity.A0D = dialogC37024HhJA00;
            }
            dialogC37024HhJA00.show();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0130  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        char c;
        super.A31(bundle);
        this.A00 = AbstractC36438HSt.A0Z(this);
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        AnonymousClass066.A00(bundleA0B);
        this.A09 = bundleA0B.getString(AbstractC36434HSp.A00(97));
        this.A07 = bundleA0B.getString(AbstractC76793hO.A00(378));
        this.A08 = bundleA0B.getString(AbstractC76793hO.A00(380));
        this.A0A = bundleA0B.getString(AbstractC36434HSp.A00(39));
        C48651NEp c48651NEp = this.A05;
        String str = this.A09;
        EnumC39978Ixz enumC39978Ixz = (EnumC39978Ixz) EnumHelper.A00(bundleA0B.getString(AbstractC76793hO.A00(379)), EnumC39978Ixz.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        int iAtr = C18N.A0Q(c48651NEp.A00).Atr(C18N.A0S(((C29051Hk) c48651NEp.A01.get()).A04(AbstractC28041Cc.A0B, "settings/appointment_calendar_export/").A06(AbstractC10760Rg.A0Z(str, "/")), "sync_mode"), 0);
        if (enumC39978Ixz == null) {
            c = 0;
            if ((iAtr & 8) == 8 && (c & 4) == 4) {
                iAtr = 0;
                c48651NEp.A01(str, 0);
            }
        } else {
            int iOrdinal = enumC39978Ixz.ordinal();
            if (iOrdinal != 1) {
                if (iOrdinal != 3) {
                    iAtr = iOrdinal == 4 ? 10 : 9;
                    c = 0;
                    if ((iAtr & 8) == 8) {
                        iAtr = 0;
                        c48651NEp.A01(str, 0);
                    }
                }
                c48651NEp.A01(str, iAtr);
            } else {
                c = 4;
                if ((iAtr & 8) == 8) {
                }
            }
        }
        this.A0B = iAtr;
        this.A0E = getIntent().getBooleanExtra("arg_clear_default_account", false);
        C02P c02p = this.A0C;
        if (c02p == C02P.A0X) {
            A1E(this, true);
            C64352vo c64352voA00 = C64352vo.A00(72);
            c64352voA00.A0A(this.A09, "page_id");
            FbUserSession fbUserSession = this.A00;
            AnonymousClass066.A00(fbUserSession);
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
            AbstractC93754aD.A1B(c84793wtA00, false);
            c84793wtA00.A03.A01 = RequestPriority.INTERACTIVE;
            AbstractC93734aB.A1N(c84793wtA00, 740420216588428L);
            AbstractC36439HSu.A0b(this.A0G).A04(LWn.A00(this, 10), c1obA02.A03(c84793wtA00), "fetch_calendar_export_upsell_model");
        } else if (c02p == C02P.A0Q) {
            A1A(this);
        } else {
            A1C(this);
        }
        NCL ncl = this.A04;
        String str2 = this.A09;
        String str3 = this.A0A;
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(C45061LNe.A00(AbstractC44810L6p.A09(ncl.A00)), "services_start_calendar_export_upsell_flow");
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A09("page_id", str2);
            abstractC62122riA0G.A09("referrer", str3);
            abstractC62122riA0G.A03();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        super.A32(bundle);
        this.A03 = ECF.A0U(this, 49494);
        this.A05 = (C48651NEp) AbstractC272018e.A05(98653);
        this.A04 = (NCL) AbstractC272018e.A05(115357);
        this.A0C = (C02P) AbstractC93734aB.A11();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i, int i2, Intent intent) {
        Status status;
        O2L o2l;
        if (i != 1) {
            if (i != 2) {
                super.onActivityResult(i, i2, intent);
                return;
            }
            return;
        }
        C48358Mzw c48358Mzw = NKI.A00;
        if (intent != null) {
            status = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount == null) {
                if (status == null) {
                    status = Status.A06;
                }
                o2l = new O2L();
                o2l.A00 = null;
            } else {
                status = Status.A08;
                o2l = new O2L();
                o2l.A00 = googleSignInAccount;
            }
        }
        o2l.A01 = status;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int i3 = status.A00;
        if (i3 > 0) {
            int i4 = i3 == 12501 ? 8 : 7;
            A1D(this, i4);
        }
        GoogleSignInAccount googleSignInAccount2 = o2l.A00;
        if (googleSignInAccount2 != null) {
            String str = googleSignInAccount2.A07;
            A1E(this, true);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            FbUserSession fbUserSession = this.A00;
            AnonymousClass066.A00(fbUserSession);
            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, ((FbUserSessionImpl) fbUserSession).A02, "actor_id");
            C06T.A00(c06tA0Q, this.A09, "page_id");
            c06tA0Q.A0I(AbstractC93734aB.A0Q(anonymousClass067, str, "sensitive_string_value"), "auth_code");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
            C5LB c5lbA0b = AbstractC36439HSu.A0b(this.A0G);
            FbUserSession fbUserSession2 = this.A00;
            AnonymousClass066.A00(fbUserSession2);
            C1OB c1obA02 = C1O9.A02(fbUserSession2);
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45638LhY.class, "ServicesExternalCalendarProviderSaveTokensMutation", null, "input", "fbandroid", -46270688, 384, 2080758723L, 2080758723L, false, true));
            AbstractC93734aB.A1N(c99824lLA02, 740420216588428L);
            c5lbA0b.A04(new C37819Hy1(this, 4), c1obA02.A04(c99824lLA02), "save_auth_token");
            return;
        }
        AbstractC165617oR.A1T(ECF.A10(this.A03), 2132023194);
        A1D(this, i4);
    }
}
