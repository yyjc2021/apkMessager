package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9Bq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C193589Bq extends C62082rd {
    public static final String __redex_internal_original_name = "AfterHoursFragment";
    public FbUserSession A00;
    public ThreadKey A01;
    public AbstractC191478zr A02;
    public LithoView A04;
    public final C273418w A06 = C273318u.A00(67836);
    public final C273418w A07 = AbstractC165607oQ.A0M();
    public String A03 = "";
    public String A05 = "";

    @NeverInline
    public C193589Bq() {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Name name;
        String str;
        int iA02 = C0DX.A02(1521761061);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.A00 = C18P.A0K();
        Bundle bundle2 = this.mArguments;
        String str2 = "";
        if (bundle2 != null) {
            String string = bundle2.getString("LOCAL_CALL_ID");
            if (string == null) {
                string = "";
            }
            this.A03 = string;
        }
        String str3 = this.A03;
        if (str3 == null) {
            IllegalArgumentException illegalArgumentExceptionA0j = C18N.A0j();
            C0DX.A08(-1976631541, iA02);
            throw illegalArgumentExceptionA0j;
        }
        AbstractC191478zr abstractC191478zrA00 = !AbstractC18130li.A0Q(str3) ? AbstractC176918Pr.A00(AbstractC165627oS.A0r(this.A03)) : null;
        this.A02 = abstractC191478zrA00;
        ThreadKey threadKey = abstractC191478zrA00 != null ? abstractC191478zrA00.A00 : null;
        this.A01 = threadKey;
        if (threadKey != null) {
            C273418w.A0G(this.A06);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            User userA00 = C125315v5.A00(fbUserSession, threadKey);
            if (userA00 != null && (name = userA00.A0a) != null && (str = name.displayName) != null) {
                str2 = str;
            }
            this.A05 = str2;
        }
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0058, viewGroup, false);
        C0DX.A08(-399018035, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-252738216);
        this.A04 = null;
        super.onDestroyView();
        C0DX.A08(-987964537, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010e  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        FbUserSession fbUserSession;
        Resources resources;
        String str;
        Resources resources2;
        String str2;
        Resources resources3;
        C26u c26uA01;
        C1GB c56822gc;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = (LithoView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b121b);
        this.A04 = lithoView;
        if (lithoView != null) {
            C41681s6 c41681s6 = new C41681s6(view.getContext());
            Context context = getContext();
            C26T c26tA0X = null;
            if (context != null) {
                C271918d c271918d = new C271918d(context, 66204);
                AbstractC191478zr abstractC191478zr = this.A02;
                if (abstractC191478zr != null) {
                    str2 = "fbUserSession";
                    if (abstractC191478zr instanceof C185368ng) {
                        FbUserSession fbUserSession2 = this.A00;
                        if (fbUserSession2 != null) {
                            C51332Ox c51332OxA0J = ((C36571hz) C1C7.A02(null, fbUserSession2, 16670)).A0J(((C185368ng) abstractC191478zr).A00, true);
                            c26uA01 = C26D.A01(c41681s6, null, 0);
                            c26uA01.A2U();
                            FbUserSession fbUserSession3 = this.A00;
                            if (fbUserSession3 != null) {
                                C53292Zf c53292Zf = AbstractC53282Ze.A00;
                                C24750yX.A0D(c53292Zf);
                                MigColorScheme migColorScheme = (MigColorScheme) c271918d.get();
                                EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
                                c56822gc = new C53312Zh(fbUserSession3, null, c53292Zf, enumC53302Zg, enumC53302Zg, migColorScheme, c51332OxA0J, "Profile Picture", null, null);
                                c26tA0X = AbstractC165607oQ.A0X(c26uA01, c56822gc);
                            }
                        }
                    } else {
                        c26uA01 = C26D.A01(c41681s6, null, 0);
                        c26uA01.A2U();
                        FbUserSession fbUserSession4 = this.A00;
                        if (fbUserSession4 != null) {
                            C273418w.A0G(this.A06);
                            ThreadKey threadKey = this.A01;
                            FbUserSession fbUserSession5 = this.A00;
                            if (fbUserSession5 != null) {
                                User userA00 = C125315v5.A00(fbUserSession5, threadKey);
                                c56822gc = new C56822gc(fbUserSession4, null, (MigColorScheme) c271918d.get(), new C56812gb(null, C24750yX.A07(userA00 != null ? userA00.A0n : null)), null, null, null, null, 1, 0, false, false);
                                c26tA0X = AbstractC165607oQ.A0X(c26uA01, c56822gc);
                            }
                        }
                    }
                }
            }
            lithoView.A10(c26tA0X);
            ((TextView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b1080)).setText(this.A05);
            TextView textView = (TextView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b039b);
            Context context2 = getContext();
            textView.setText((context2 != null || (resources3 = context2.getResources()) == null) ? null : resources3.getString(2132018151));
            TextView textView2 = (TextView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b03a0);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            fbUserSession = this.A00;
            String string = null;
            if (fbUserSession == null) {
                C8N9 c8n9 = (C8N9) C1C7.A02(null, fbUserSession, 66039);
                if (c8n9.A01 != null && (!AbstractC18130li.A0Q(r0)) && (str = c8n9.A00) != null && (!AbstractC18130li.A0Q(str))) {
                    sbA0k.append("\n");
                    Context context3 = getContext();
                    sbA0k.append((context3 == null || (resources2 = context3.getResources()) == null) ? null : resources2.getString(2132018150));
                    sbA0k.append("\n");
                    sbA0k.append(c8n9.A00);
                    sbA0k.append("\n");
                    sbA0k.append(c8n9.A01);
                    sbA0k.append("\n");
                }
                sbA0k.append("\n");
                Context context4 = getContext();
                if (context4 != null && (resources = context4.getResources()) != null) {
                    string = resources.getString(2132018148);
                }
                sbA0k.append(string);
                textView2.setText(C24750yX.A03(sbA0k));
                Context context5 = getContext();
                if (context5 != null) {
                    Object objA07 = AbstractC272018e.A07(context5, 69059);
                    TextView textView3 = (TextView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b00d4);
                    Resources resourcesA05 = AbstractC93744aC.A05(this);
                    C24750yX.A0C(resourcesA05);
                    textView3.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, AbstractC36561HYo.A00(resourcesA05, C01903.after_hours_close_button_background, AbstractC165617oR.A0D(this.A07).A04(EnumC34131dQ.A2L)), (Drawable) null, (Drawable) null);
                    textView3.setOnClickListener(new A7l(this, objA07, 2));
                    return;
                }
                return;
            }
            str2 = "fbUserSession";
        } else {
            ((TextView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b1080)).setText(this.A05);
            TextView textView4 = (TextView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b039b);
            Context context22 = getContext();
            if (context22 != null) {
                textView4.setText((context22 != null || (resources3 = context22.getResources()) == null) ? null : resources3.getString(2132018151));
                TextView textView22 = (TextView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b03a0);
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                fbUserSession = this.A00;
                String string2 = null;
                if (fbUserSession == null) {
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }
}
