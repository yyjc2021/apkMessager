package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.litho.LithoView;
import com.facebook.messaging.nativepagereply.faq.creation.BusinessInboxFAQCreationActivity;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionDetailsModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionListModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionSettingModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseSuggestedQuestionListModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F4J extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "BusinessInboxFAQSettingFragment";
    public FbUserSession A00;
    public GE2 A01;
    public C179398by A02;
    public String A03;
    public final C273418w A04 = C27791Ba.A01(this, 65619);
    public final C0K4 A07 = AnonymousClass016.A01(new C188458uW(this, 39));
    public final C273418w A05 = C27791Ba.A01(this, 49494);
    public final C35221Gng A06 = new C35221Gng(this);

    public static final ImmutableList A01(ImmutableList immutableList, ImmutableList immutableList2) {
        C24750yX.A0G(immutableList, 0);
        ArrayList arrayListA0v = AnonymousClass001.A0v(immutableList2);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = arrayListA0v.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str = (String) next;
            if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                Iterator<E> it2 = immutableList.iterator();
                while (it2.hasNext()) {
                    if (C24750yX.areEqual(((AutomatedResponseCustomQuestionModel) it2.next()).A03, str)) {
                        break;
                    }
                }
            }
            if (!AbstractC29281Ij.A09(str)) {
                arrayListA0t.add(next);
            }
        }
        return C18N.A0d(arrayListA0t);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02(ImmutableList immutableList, Boolean bool) {
        ImmutableList immutableListA0c;
        ImmutableList immutableListA0c2;
        String str = "faqDetailsStorageHandler";
        if (bool == null) {
            C179398by c179398by = this.A02;
            if (c179398by != null) {
                AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel = c179398by.A00().A01;
                if (automatedResponseCustomQuestionSettingModel == null || (bool = Boolean.valueOf(automatedResponseCustomQuestionSettingModel.A02)) == null) {
                    return;
                }
                if (bool.booleanValue()) {
                }
            }
        } else {
            if (bool.booleanValue()) {
                return;
            }
            if (immutableList == null) {
                C179398by c179398by2 = this.A02;
                if (c179398by2 != null) {
                    AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel = c179398by2.A00().A00;
                    if (automatedResponseCustomQuestionListModel == null || (immutableListA0c = automatedResponseCustomQuestionListModel.A00) == null) {
                        immutableListA0c = C18N.A0c();
                    }
                    C179398by c179398by3 = this.A02;
                    if (c179398by3 != null) {
                        AutomatedResponseSuggestedQuestionListModel automatedResponseSuggestedQuestionListModelA01 = c179398by3.A01();
                        if (automatedResponseSuggestedQuestionListModelA01 == null || (immutableListA0c2 = automatedResponseSuggestedQuestionListModelA01.A00) == null) {
                            immutableListA0c2 = C18N.A0c();
                        }
                        immutableList = A01(immutableListA0c, immutableListA0c2);
                        if (!immutableList.isEmpty()) {
                        }
                    }
                }
            } else {
                if (!immutableList.isEmpty()) {
                    return;
                }
                GE2 ge2 = this.A01;
                if (ge2 != null) {
                    FbUserSession fbUserSession = ge2.A00;
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1654));
                    if (c62112rgA0A.isSampled()) {
                        C62112rg.A06(c62112rgA0A, "business_inbox_faq");
                        C62112rg.A03(new C30537ERq(), c62112rgA0A, fbUserSession);
                        return;
                    }
                    return;
                }
                str = "faqLogger";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String string;
        super.A1S(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        String str = "fbUserSession";
        if (fbUserSessionA0L != null) {
            this.A01 = (GE2) C1C7.A05(fbUserSessionA0L, 67625);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                this.A02 = (C179398by) C1C7.A05(fbUserSession, 66612);
                ((C4EB) C18N.A0q(this.A07)).Cm1();
                Bundle bundle2 = this.mArguments;
                if (bundle2 == null || (string = bundle2.getString("arg_entry_point")) == null) {
                    string = XplatRemoteAsset.UNKNOWN;
                }
                this.A03 = string;
                C179398by c179398by = this.A02;
                if (c179398by == null) {
                    str = "faqDetailsStorageHandler";
                } else {
                    str = "entryPoint";
                    ((C32987Fgk) AbstractC29061Hl.A06(c179398by.A00, 100674)).A01(string);
                    String str2 = this.A03;
                    if (str2 != null) {
                        GE2 ge2 = this.A01;
                        if (ge2 != null) {
                            ge2.A05(str2);
                            A02(null, null);
                            return;
                        }
                        str = "faqLogger";
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC25831CFz
    public void A1d() {
        A1c();
        A1f(false);
    }

    public final void A1e(AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel, String str) {
        C070909i c070909iA0M = C18O.A0M();
        Intent intentPutExtra = C18N.A0E(getContext(), BusinessInboxFAQCreationActivity.class).putExtra("faq_creation_activity_mode", str);
        String str2 = this.A03;
        if (str2 == null) {
            C24750yX.A0O("entryPoint");
            throw C0RU.createAndThrow();
        }
        c070909iA0M.A0B(getContext(), intentPutExtra.putExtra("faq_creation_activity_entry_point", str2).putExtra("faq_creation_activity_editing_faq_model", automatedResponseCustomQuestionModel));
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A1f(boolean z) {
        boolean z2;
        boolean z3;
        ImmutableList immutableListM410of;
        ImmutableList immutableListA0c;
        FbUserSession fbUserSession;
        Context context = getContext();
        if (context != null) {
            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
            LithoView lithoView = ((AbstractC25831CFz) this).A01;
            if (lithoView != null) {
                C27605CyS c27605CyS = new C27605CyS();
                c27605CyS.A01 = 2132022530;
                c27605CyS.A01(GwU.A00(this, 21));
                C27357CtL c27357CtLA00 = c27605CyS.A00();
                C179398by c179398by = this.A02;
                String str = "faqDetailsStorageHandler";
                if (c179398by != null) {
                    AutomatedResponseCustomQuestionDetailsModel automatedResponseCustomQuestionDetailsModelA00 = c179398by.A00();
                    AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel = automatedResponseCustomQuestionDetailsModelA00.A01;
                    if (automatedResponseCustomQuestionSettingModel != null) {
                        z2 = automatedResponseCustomQuestionSettingModel.A02;
                        z3 = automatedResponseCustomQuestionSettingModel.A03;
                    } else {
                        z2 = false;
                        z3 = false;
                    }
                    AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel = automatedResponseCustomQuestionDetailsModelA00.A00;
                    if (automatedResponseCustomQuestionListModel == null || (immutableListM410of = automatedResponseCustomQuestionListModel.A00) == null) {
                        immutableListM410of = ImmutableList.m410of();
                    }
                    C24750yX.A0F(immutableListM410of);
                    C179398by c179398by2 = this.A02;
                    if (c179398by2 != null) {
                        AutomatedResponseSuggestedQuestionListModel automatedResponseSuggestedQuestionListModelA01 = c179398by2.A01();
                        if (automatedResponseSuggestedQuestionListModelA01 == null || (immutableListA0c = automatedResponseSuggestedQuestionListModelA01.A00) == null) {
                            immutableListA0c = C18N.A0c();
                        }
                        ImmutableList immutableListA01 = A01(immutableListM410of, immutableListA0c);
                        if (z) {
                            GE2 ge2 = this.A01;
                            if (ge2 == null) {
                                str = "faqLogger";
                            } else {
                                String str2 = this.A03;
                                if (str2 == null) {
                                    str = "entryPoint";
                                } else {
                                    ge2.A05(str2);
                                    A02(immutableListA01, Boolean.valueOf(z2));
                                    fbUserSession = this.A00;
                                    if (fbUserSession == null) {
                                    }
                                }
                            }
                        } else {
                            fbUserSession = this.A00;
                            if (fbUserSession == null) {
                                MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(this);
                                C34204GCh c34204GCh = new C34204GCh(c41681s6A0L, automatedResponseCustomQuestionDetailsModelA00, this, immutableListA01);
                                C24750yX.A0G(immutableListM410of, 5);
                                C31972Ewc c31972Ewc = new C31972Ewc();
                                c31972Ewc.A00 = fbUserSession;
                                c31972Ewc.A02 = migColorSchemeA0k;
                                c31972Ewc.A05 = z2;
                                c31972Ewc.A06 = z3;
                                c31972Ewc.A03 = immutableListM410of;
                                c31972Ewc.A04 = immutableListA01;
                                c31972Ewc.A01 = c34204GCh;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView.A11(A1Z(c31972Ewc, c41681s6A0L, c27357CtLA00));
                                return;
                            }
                            str = "fbUserSession";
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
        }
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 911738725);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(1072421027, iA05);
        return lithoViewA08;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(417870347);
        ((C4EB) C18N.A0q(this.A07)).DGl();
        super.onDestroy();
        C0DX.A08(-746632261, iA02);
    }
}
