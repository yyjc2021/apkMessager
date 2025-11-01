package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.84K, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C84K implements InterfaceC22350AkB {
    public static final Set A05;
    public final C273418w A00;
    public final Context A01;
    public final FbUserSession A02;
    public final ThreadKey A03;
    public final EnumC93794aH A04;

    static {
        Set setSingleton = Collections.singleton("xma_profile_directory_item");
        C24750yX.A0C(setSingleton);
        A05 = setSingleton;
    }

    public C84K(Context context, FbUserSession fbUserSession, ThreadKey threadKey, EnumC93794aH enumC93794aH) {
        C18Q.A0J(1, context, enumC93794aH, threadKey, fbUserSession);
        this.A01 = context;
        this.A04 = enumC93794aH;
        this.A03 = threadKey;
        this.A02 = fbUserSession;
        this.A00 = C273318u.A00(66261);
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7 A[RETURN] */
    @Override // p000X.InterfaceC22350AkB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        Uri uriBuild;
        Uri.Builder builder;
        C24750yX.A0H(c113955Wf, 1, c130906Du);
        Set set = A05;
        String str = c130906Du.A06;
        if ((set.contains(str) || C83x.A04.contains(str)) && (uriBuild = c130906Du.A00) != null) {
            C139896gf c139896gf = C139896gf.A00;
            FbUserSession fbUserSession = this.A02;
            if (c139896gf.A01(uriBuild)) {
                Context context = this.A01;
                if (C0Nt.A04(context.getPackageManager(), "com.facebook.katana")) {
                    if (uriBuild.getQueryParameterNames().containsAll(C139896gf.A01)) {
                        String queryParameter = uriBuild.getQueryParameter("id");
                        String queryParameter2 = uriBuild.getQueryParameter("directory_title");
                        String queryParameter3 = uriBuild.getQueryParameter("directory_section_type");
                        String queryParameter4 = uriBuild.getQueryParameter("directory_item_id");
                        if (queryParameter != null && queryParameter.length() != 0 && queryParameter2 != null && queryParameter2.length() != 0 && queryParameter3 != null && queryParameter3.length() != 0 && queryParameter4 != null && queryParameter4.length() != 0) {
                            builder = new Uri.Builder();
                            builder.scheme("fb").authority("profile").appendPath(queryParameter).appendQueryParameter("directory_title", queryParameter2).appendQueryParameter("directory_section_type", queryParameter3).appendQueryParameter("directory_item_id", queryParameter4);
                            uriBuild = builder.build();
                            if (uriBuild == null) {
                                return false;
                            }
                        }
                    } else if (uriBuild.getQueryParameterNames().contains("profile_field_type")) {
                        String queryParameter5 = uriBuild.getQueryParameter("id");
                        String queryParameter6 = uriBuild.getQueryParameter("profile_field_type");
                        String queryParameter7 = uriBuild.getQueryParameter("profile_field_experience_id");
                        String queryParameter8 = uriBuild.getQueryParameter("profile_field_relationship_id");
                        String queryParameter9 = uriBuild.getQueryParameter("profile_field_page_id");
                        if (queryParameter5 != null && queryParameter5.length() != 0 && queryParameter6 != null && queryParameter6.length() != 0) {
                            builder = new Uri.Builder();
                            builder.scheme("fb").authority("profile").appendPath(queryParameter5).appendQueryParameter("profile_field_type", queryParameter6);
                            if (queryParameter7 != null) {
                                builder.appendQueryParameter("profile_field_experience_id", queryParameter7);
                            }
                            if (queryParameter8 != null) {
                                builder.appendQueryParameter("profile_field_relationship_id", queryParameter8);
                            }
                            if (queryParameter9 != null) {
                                builder.appendQueryParameter("profile_field_page_id", queryParameter9);
                            }
                            uriBuild = builder.build();
                            if (uriBuild == null) {
                            }
                        }
                    }
                }
                ((C187228rQ) C273418w.A0D(this.A00)).A03(context, uriBuild, fbUserSession, this.A03, this.A04, c113955Wf, null);
                return true;
            }
        }
        return false;
    }
}
