package com.facebook.orca.notify.mute;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22361AkM;
import p000X.AbstractC48312Ay;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C33987FzQ;
import p000X.C34021G0m;
import p000X.C35510GtZ;
import p000X.C40321pS;
import p000X.C93784aG;
import p000X.DialogInterfaceC37358Hog;
import p000X.ECH;
import p000X.EnumC28011By;
import p000X.EnumC32452FKu;
import p000X.FL9;
import p000X.GJ8;
import p000X.GRc;
import p000X.GTN;
import p000X.GUS;
import p000X.GUV;
import p000X.GoB;
import p000X.GwN;
import p000X.HNL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MuteNotificationsDialogFragment extends AbstractC48312Ay {
    public FbUserSession A01;
    public EnumC28011By A02;
    public ThreadKey A03;
    public FL9 A04;
    public EnumC32452FKu A05;
    public HNL A06;
    public MigColorScheme A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public final C273418w A0F = C273318u.A02(this, 16689);
    public final C273418w A0C = C273318u.A02(this, 101045);
    public final C273418w A0D = C273318u.A00(101046);
    public final C273418w A0E = C273318u.A00(100572);
    public int A00 = -1;

    /* JADX WARN: Removed duplicated region for block: B:25:0x010d  */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Dialog A0y(Bundle bundle) {
        String str;
        String strA00;
        int i;
        EnumC32452FKu enumC32452FKu = this.A05;
        if (enumC32452FKu == null) {
            str = "muteType";
        } else {
            if (enumC32452FKu == EnumC32452FKu.A05) {
                C273418w.A0G(this.A0D);
                FbUserSession fbUserSession = this.A01;
                if (fbUserSession != null) {
                    Context contextRequireContext = requireContext();
                    int i2 = this.A00;
                    C34021G0m c34021G0m = (C34021G0m) C273418w.A0D(this.A0E);
                    if (c34021G0m.A00 == null) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        c34021G0m.A00 = arrayListA0t;
                        EnumC32452FKu enumC32452FKu2 = EnumC32452FKu.A03;
                        Context context = c34021G0m.A01;
                        String strA0t = C18N.A0t(context, 2132034246);
                        C35510GtZ c35510GtZ = new C35510GtZ();
                        c35510GtZ.A00 = enumC32452FKu2;
                        c35510GtZ.A01 = strA0t;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(c35510GtZ);
                        List list = c34021G0m.A00;
                        if (list != null) {
                            EnumC32452FKu enumC32452FKu3 = EnumC32452FKu.A02;
                            String strA0t2 = C18N.A0t(context, 2132034244);
                            C35510GtZ c35510GtZ2 = new C35510GtZ();
                            c35510GtZ2.A00 = enumC32452FKu3;
                            c35510GtZ2.A01 = strA0t2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            list.add(c35510GtZ2);
                        }
                        List list2 = c34021G0m.A00;
                        if (list2 != null) {
                            EnumC32452FKu enumC32452FKu4 = EnumC32452FKu.A04;
                            String strA0t3 = C18N.A0t(context, 2132034245);
                            C35510GtZ c35510GtZ3 = new C35510GtZ();
                            c35510GtZ3.A00 = enumC32452FKu4;
                            c35510GtZ3.A01 = strA0t3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            list2.add(c35510GtZ3);
                        }
                    }
                    ImmutableList immutableListA0d = C18N.A0d(c34021G0m.A00);
                    MigColorScheme migColorScheme = this.A07;
                    C33987FzQ c33987FzQ = new C33987FzQ(this);
                    GJ8 gj8 = new GJ8();
                    gj8.A04 = fbUserSession;
                    gj8.A01 = contextRequireContext;
                    gj8.A00 = i2;
                    gj8.A07 = immutableListA0d;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0d);
                    Iterator<E> it = immutableListA0d.iterator();
                    while (it.hasNext()) {
                        arrayListA1R.add(((C35510GtZ) it.next()).A01);
                    }
                    Context context2 = gj8.A01;
                    C273318u.A05(context2, 68401);
                    MigColorScheme migColorScheme2 = gj8.A05;
                    if (migColorScheme2 == null) {
                        migColorScheme2 = (MigColorScheme) C273318u.A05(context2, 66203);
                    }
                    C23061AwO c23061AwOA01 = C93784aG.A01(context2, new GwN(gj8), migColorScheme2, arrayListA1R, gj8.A00);
                    c23061AwOA01.A0M(2132034247);
                    GUS.A01(c23061AwOA01, context2.getString(2132021612), gj8, 89);
                    c23061AwOA01.A0E(gj8.A02, context2.getString(2132021593));
                    DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA01.A0L();
                    dialogInterfaceC37358HogA0L.setOnShowListener(new GUV(gj8, 3));
                    gj8.A03 = dialogInterfaceC37358HogA0L;
                    gj8.A02 = new GTN();
                    gj8.A05 = migColorScheme;
                    gj8.A06 = c33987FzQ;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return dialogInterfaceC37358HogA0L;
                }
            } else {
                FL9 fl9 = this.A04;
                str = "muteEntryPoint";
                if (fl9 != null) {
                    int iOrdinal = fl9.ordinal();
                    String strA002 = C18M.A00(2164);
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            strA00 = "thread_settings";
                            i = 1886;
                        } else if (iOrdinal == 2) {
                            strA00 = C18M.A00(2167);
                            i = 2166;
                        } else if (iOrdinal != 8) {
                            strA00 = "messenger";
                            i = 2165;
                        } else {
                            strA00 = "messenger_inbox";
                        }
                        strA002 = C18M.A00(i);
                    } else {
                        strA00 = "channel_list";
                    }
                    GRc gRc = (GRc) C273418w.A0D(this.A0C);
                    FbUserSession fbUserSession2 = this.A01;
                    if (fbUserSession2 != null) {
                        Context contextRequireContext2 = requireContext();
                        EnumC32452FKu enumC32452FKu5 = this.A05;
                        if (enumC32452FKu5 != null) {
                            ThreadKey threadKey = this.A03;
                            if (threadKey == null) {
                                str = "threadKey";
                            } else {
                                int i3 = this.A00;
                                FL9 fl92 = this.A04;
                                if (fl92 != null) {
                                    String str2 = this.A0B;
                                    if (str2 != null) {
                                        String str3 = this.A0A;
                                        String str4 = this.A08;
                                        String str5 = this.A09;
                                        return gRc.A04(contextRequireContext2, fbUserSession2, this.A02, threadKey, fl92, enumC32452FKu5, this.A06, new GoB(this), this.A07, str2, str3, str4, str5, strA00, strA002, i3);
                                    }
                                    str = "requestId";
                                }
                            }
                        }
                    }
                }
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1760489856);
        super.onCreate(bundle);
        this.A01 = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKeyA0T = AbstractC22355AkG.A0T(bundle2);
        if (threadKeyA0T == null) {
            throw AnonymousClass001.A0O();
        }
        this.A03 = threadKeyA0T;
        bundle2.getBoolean("is_mute_type_chooser_flow");
        ThreadKey threadKey = this.A03;
        if (threadKey == null) {
            C24750yX.A0O("threadKey");
            throw C0RU.createAndThrow();
        }
        Serializable serializable = bundle2.getSerializable("mute_type");
        C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.notify.bridge.MuteType");
        EnumC32452FKu enumC32452FKu = (EnumC32452FKu) serializable;
        C40321pS c40321pSA0Q = ECH.A0Q(this.A0F);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        if (!c40321pSA0Q.A0A(fbUserSession, threadKey.A06)) {
            enumC32452FKu = EnumC32452FKu.A03;
        }
        this.A05 = enumC32452FKu;
        Serializable serializable2 = bundle2.getSerializable("mute_entry_point");
        C24750yX.A0K(serializable2, "null cannot be cast to non-null type com.facebook.messaging.notify.bridge.MuteEntryPoint");
        this.A04 = (FL9) serializable2;
        String string = bundle2.getString(TraceFieldType.RequestID);
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        this.A0B = string;
        this.A00 = bundle != null ? bundle.getInt("selected_mute_item", -1) : -1;
        this.A0A = bundle2.getString("message");
        this.A08 = bundle2.getString("community_id");
        this.A09 = bundle2.getString("group_id");
        this.A07 = AbstractC22361AkM.A0V(this);
        this.A02 = (EnumC28011By) bundle2.getSerializable("folder_name");
        C0DX.A08(1260509423, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        int i = this.A00;
        if (i != -1) {
            bundle.putInt("selected_mute_item", i);
        }
    }
}
