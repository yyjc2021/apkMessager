package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.payments.form.model.FormFieldAttributes;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NQk implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f2804$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    @NeverInline
    public NQk(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f2804$t = i;
        this.A04 = obj3;
        this.A01 = obj2;
        this.A03 = obj4;
        this.A00 = obj;
        this.A02 = obj5;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws NumberFormatException {
        switch (this.f2804$t) {
            case 0:
                C41629Jkk.A00((JU5) this.A01, (C41629Jkk) this.A04, (C40207J4v) this.A00, (Function0) this.A03);
                break;
            case 1:
                CallToAction callToAction = (CallToAction) this.A00;
                String str = callToAction.A0G;
                String str2 = callToAction.A0E;
                if (str != null && str2 != null) {
                    ((GLN) C273418w.A0D(((C34411GQb) this.A04).A01)).A01((Uri) this.A03, str, str2, 0);
                }
                C34411GQb.A01((FbUserSession) this.A02, (CallToActionContextParams) this.A01, (C34411GQb) this.A04, callToAction);
                break;
            case 2:
                C27612Cya c27612Cya = (C27612Cya) this.A04;
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                List list = (List) this.A03;
                C22472AmC c22472AmC = new C22472AmC(24, this.A02, c27612Cya, this.A00);
                C26182CWq c26182CWq = (C26182CWq) AbstractC29061Hl.A06(anonymousClass473, 83175);
                SharedAlbumArgs sharedAlbumArgs = c27612Cya.A08;
                ThreadKey threadKey = sharedAlbumArgs.A01;
                long j = sharedAlbumArgs.A00;
                c26182CWq.A00(threadKey, list, c22472AmC, j);
                C22470AmA c22470AmA = (C22470AmA) C273418w.A0D(c27612Cya.A05);
                C24750yX.A0G(threadKey, 1);
                EnumC26024CNy enumC26024CNy = EnumC26024CNy.REMOVE_CONTRIBUTIONS_DIALOG;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C18N.A1R(arrayListA1R, Long.parseLong(AnonymousClass001.A0h(it)));
                }
                C22470AmA.A05(enumC26024CNy, threadKey, c22470AmA, AbstractC22351AkC.A00(457), "click", arrayListA1R, j);
                break;
            case 3:
                dialogInterface.dismiss();
                FbUserSession fbUserSession = (FbUserSession) this.A03;
                MVC mvc = (MVC) this.A01;
                InterfaceC50840OfA interfaceC50840OfA = (InterfaceC50840OfA) this.A04;
                ViewGroup viewGroup = (ViewGroup) this.A02;
                String str3 = mvc.A03;
                String str4 = mvc.A02;
                String str5 = mvc.A05;
                String str6 = mvc.A04;
                I8B i8b = mvc.A00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                OS3 os3 = mvc.A01;
                boolean z = os3 instanceof NxW;
                OS3 os32 = os3;
                if (z) {
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt instanceof EditText) {
                            C46846MSq c46846MSq = (C46846MSq) childAt.getTag();
                            String str7 = c46846MSq.A02;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            ImmutableList immutableList = c46846MSq.A01;
                            FormFieldAttributes formFieldAttributesA00 = ((C46846MSq) childAt.getTag()).A00.A00(AbstractC22356AkH.A0p((EditText) childAt));
                            C46846MSq c46846MSq2 = new C46846MSq();
                            c46846MSq2.A02 = str7;
                            c46846MSq2.A00 = formFieldAttributesA00;
                            c46846MSq2.A01 = immutableList;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builderA0x.add((Object) c46846MSq2);
                        }
                    }
                    NxW nxW = (NxW) os3;
                    String str8 = nxW.A02;
                    SY0 sy0 = nxW.A00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ImmutableList immutableListBuild = builderA0x.build();
                    NxW nxW2 = new NxW();
                    nxW2.A02 = str8;
                    nxW2.A00 = sy0;
                    nxW2.A01 = immutableListBuild;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    os32 = nxW2;
                }
                MVC mvc2 = new MVC();
                mvc2.A03 = str3;
                mvc2.A02 = str4;
                mvc2.A05 = str5;
                mvc2.A04 = str6;
                mvc2.A01 = os32;
                mvc2.A00 = i8b;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC50840OfA.BQi(fbUserSession, mvc2);
                break;
            case 4:
                ((N1b) this.A04).A01("ax_not_enabled_submit");
                C49827O0f c49827O0f = (C49827O0f) this.A00;
                C49827O0f.A01((Context) this.A02, (FbUserSession) this.A03, (C48265MyI) this.A01, c49827O0f);
                break;
        }
    }
}
