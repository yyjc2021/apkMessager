package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.stickers.model.Sticker;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;

/* renamed from: X.H6c */
/* loaded from: classes7.dex */
public final class C35890H6c implements E91 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ Fragment A02;
    public final /* synthetic */ C0X0 A03;
    public final /* synthetic */ C1518378o A04;
    public final /* synthetic */ C146426sY A05;
    public final /* synthetic */ Sticker A06;
    public final /* synthetic */ InterfaceC22548AnS A07;
    public final /* synthetic */ CKJ A08;
    public final /* synthetic */ EnumMap A09;
    public final /* synthetic */ Function0 A0A;
    public final /* synthetic */ boolean A0B;

    public C35890H6c(Context context, View view, Fragment fragment, C0X0 c0x0, C1518378o c1518378o, C146426sY c146426sY, Sticker sticker, InterfaceC22548AnS interfaceC22548AnS, CKJ ckj, EnumMap enumMap, Function0 function0, boolean z) {
        this.A06 = sticker;
        this.A05 = c146426sY;
        this.A0B = z;
        this.A08 = ckj;
        this.A04 = c1518378o;
        this.A00 = context;
        this.A01 = view;
        this.A02 = fragment;
        this.A03 = c0x0;
        this.A07 = interfaceC22548AnS;
        this.A09 = enumMap;
        this.A0A = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x013a  */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.E91
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void BwT(boolean z, boolean z2) {
        CKJ ckj;
        C146426sY c146426sY;
        FbUserSession fbUserSession;
        ImmutableList.Builder builder;
        C31749Erp c31749ErpA01;
        ImmutableList<C31749Erp> immutableListA01;
        Sticker sticker = this.A06;
        String str = sticker.A0F;
        if (AbstractC188278uD.A00(str)) {
            c146426sY = this.A05;
            fbUserSession = c146426sY.A01;
            boolean z3 = this.A0B;
            ckj = this.A08;
            C31749Erp c31749Erp = new C31749Erp(new C146446sa(), EnumC146436sZ.A02, 2132023127);
            C31749Erp c31749Erp2 = new C31749Erp(new C146446sa(), EnumC146436sZ.A04, 2132023128);
            C31749Erp c31749Erp3 = new C31749Erp((C35892H6e) C273418w.A0D(c146426sY.A0B), EnumC146436sZ.A05, 2132023131);
            C31749Erp c31749Erp4 = new C31749Erp((C35891H6d) C273418w.A0D(c146426sY.A0A), EnumC146436sZ.A03, 2132023130);
            C31749Erp c31749Erp5 = new C31749Erp(new C146446sa(), EnumC146436sZ.A07, 2132023129);
            ?? A0t = AnonymousClass001.A0t();
            if (ckj != CKJ.A04) {
                A0t.add(c146426sY.A0E);
            } else {
                String str2 = sticker.A0E;
                if (str2 == null || !Pattern.compile("\"[^\"]*\"").matcher(str2).find(0)) {
                    C0M4 c0m4A0I = AbstractC165607oQ.A0I(c146426sY.A07);
                    boolean z4 = c146426sY.A0F;
                    if (z4 || !C18N.A1X(C1CO.A03(), 72339988137643852L)) {
                        c0m4A0I.get();
                        if (z4 && C18N.A1X(C1CO.A03(), 72339988137906000L)) {
                            C273418w.A0G(c146426sY.A0C);
                            if (C143076mW.A03(sticker)) {
                                c31749Erp = c31749Erp2;
                            }
                            A0t.add(c31749Erp);
                        }
                    }
                } else {
                    C0M4 c0m4A0I2 = AbstractC165607oQ.A0I(c146426sY.A07);
                    boolean z5 = c146426sY.A0F;
                    if (z5 || !C18N.A1X(C1CO.A03(), 72339988137774926L)) {
                        c0m4A0I2.get();
                        if (z5 && C18N.A1X(C1CO.A03(), 72339988137971537L)) {
                        }
                    }
                }
            }
            boolean z6 = c146426sY.A0F;
            if (!z6 || C18N.A1X(C146606sq.A00((C146606sq) C273418w.A0D(c146426sY.A07)), 36319566308195781L)) {
                A0t.add(c31749Erp3);
                A0t.add(c31749Erp4);
            }
            if (((C9wA) C273418w.A0D(c146426sY.A04)).A00(sticker, true, z6)) {
                A0t.add(z2 ? C146426sY.A01(fbUserSession, c146426sY, ckj) : C146426sY.A00(fbUserSession, c146426sY, ckj));
            }
            immutableListA01 = A0t;
            if (ckj == CKJ.A03) {
                A0t.add(c31749Erp5);
                immutableListA01 = A0t;
            } else if (z3) {
                C273418w.A0G(c146426sY.A02);
                immutableListA01 = A0t;
                if (z6) {
                    c31749Erp5 = c146426sY.A0D;
                    A0t.add(c31749Erp5);
                    immutableListA01 = A0t;
                }
            }
        } else {
            ckj = this.A08;
            if (ckj == CKJ.A05) {
                c146426sY = this.A05;
                fbUserSession = c146426sY.A01;
                C9wA c9wA = (C9wA) C273418w.A0D(c146426sY.A04);
                boolean z7 = c146426sY.A0F;
                boolean zA00 = c9wA.A00(sticker, z, z7);
                boolean z8 = this.A0B;
                builder = ImmutableList.builder();
                builder.add((Object) c146426sY.A0E);
                if (zA00) {
                    builder.add((Object) (z2 ? C146426sY.A01(fbUserSession, c146426sY, ckj) : C146426sY.A00(fbUserSession, c146426sY, ckj)));
                }
                if (z8) {
                    C273418w.A0G(c146426sY.A02);
                    if (z7) {
                        c31749ErpA01 = c146426sY.A0D;
                        builder.add((Object) c31749ErpA01);
                    }
                }
                immutableListA01 = C1C4.A01(builder);
            } else {
                c146426sY = this.A05;
                fbUserSession = c146426sY.A01;
                boolean zA002 = ((C9wA) C273418w.A0D(c146426sY.A04)).A00(sticker, z, c146426sY.A0F);
                builder = ImmutableList.builder();
                builder.add((Object) c146426sY.A0E);
                if (zA002) {
                    c31749ErpA01 = z2 ? C146426sY.A01(fbUserSession, c146426sY, ckj) : C146426sY.A00(fbUserSession, c146426sY, ckj);
                    builder.add((Object) c31749ErpA01);
                }
                immutableListA01 = C1C4.A01(builder);
            }
        }
        C1518378o c1518378o = this.A04;
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA01);
        for (C31749Erp c31749Erp6 : immutableListA01) {
            GSX gsxA01 = GSX.A01();
            gsxA01.A03 = c31749Erp6.A00;
            gsxA01.A02 = c31749Erp6.A02.ordinal();
            arrayListA1R.add(new MenuDialogItem(gsxA01));
        }
        c1518378o.A03 = arrayListA1R;
        c1518378o.A04 = true;
        if (immutableListA01.isEmpty()) {
            return;
        }
        Context context = this.A00;
        View view = this.A01;
        Fragment fragment = this.A02;
        C0X0 c0x0 = this.A03;
        InterfaceC22548AnS interfaceC22548AnS = this.A07;
        EnumMap enumMap = this.A09;
        Function0 function0 = this.A0A;
        MenuDialogFragment menuDialogFragmentA06 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
        if (c146426sY.A00 != null) {
            menuDialogFragmentA06.A00 = 0.0f;
            menuDialogFragmentA06.A01 = new GUT(view, c146426sY, 1);
        }
        menuDialogFragmentA06.A02 = new C35106Gkg(context, view, fragment, c0x0, fbUserSession, c146426sY, sticker, interfaceC22548AnS, ckj, enumMap, immutableListA01);
        if (AbstractC188278uD.A00(str)) {
            function0.invoke();
        }
        menuDialogFragmentA06.A1G(ECF.A0F(c0x0), "MESSENGER_DEFAULT_STICKER_LONG_PRESS_MENU_DIALOG_TAG", true);
    }
}
