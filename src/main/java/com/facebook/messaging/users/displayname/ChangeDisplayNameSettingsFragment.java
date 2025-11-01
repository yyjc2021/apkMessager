package com.facebook.messaging.users.displayname;

import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutorService;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AbstractC44809L6o;
import p000X.C0DE;
import p000X.C0DK;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18P;
import p000X.C1ER;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C32913Feg;
import p000X.C33953Fym;
import p000X.C33954Fyn;
import p000X.C62082rd;
import p000X.ECH;
import p000X.ECI;
import p000X.EOH;
import p000X.GPW;
import p000X.ViewOnClickListenerC34509Gah;

/* loaded from: classes7.dex */
public final class ChangeDisplayNameSettingsFragment extends C62082rd implements CallerContextable {
    public TextView A00;
    public TextView A01;
    public FbUserSession A02;
    public BlueServiceOperationFactory A03;
    public C1ER A04;
    public C33953Fym A05;
    public EditDisplayNameEditText A06;
    public GPW A07;
    public C32913Feg A08;
    public ExecutorService A09;
    public InputMethodManager A0A;
    public ListenableFuture A0B;
    public final C273418w A0E = C273318u.A00(49277);
    public final C273418w A0D = AbstractC22354AkF.A09();
    public final C273418w A0C = C273518x.A00(69405);

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v24 android.widget.EditText, still in use, count: 2, list:
          (r0v24 android.widget.EditText) from 0x0054: IF  (r0v24 android.widget.EditText) == (null android.widget.EditText)  -> B:78:0x0043 A[HIDDEN]
          (r0v24 android.widget.EditText) from 0x005c: PHI (r0v8 android.widget.EditText) = (r0v7 android.widget.EditText), (r0v24 android.widget.EditText) binds: [B:87:0x0059, B:84:0x0054] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:114)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public static final void A01(com.facebook.messaging.users.displayname.ChangeDisplayNameSettingsFragment r7) {
        /*
            com.google.common.util.concurrent.ListenableFuture r0 = r7.A0B
            if (r0 == 0) goto Lb
            boolean r0 = r0.isDone()
            if (r0 != 0) goto Lb
            return
        Lb:
            android.view.inputmethod.InputMethodManager r1 = r7.A0A
            if (r1 != 0) goto L19
            java.lang.String r0 = "inputMethodManager"
        L11:
            p000X.C24750yX.A0O(r0)
        L14:
            X.0RU r0 = p000X.C0RU.createAndThrow()
            throw r0
        L19:
            com.facebook.messaging.users.displayname.EditDisplayNameEditText r0 = r7.A06
            java.lang.String r3 = "editDisplayNameEditText"
            if (r0 == 0) goto L3b
            p000X.AbstractC22359AkK.A1A(r0, r1)
            X.Feg r4 = r7.A08
            if (r4 != 0) goto L29
            java.lang.String r0 = "changeNameMutationHandler"
            goto L11
        L29:
            com.facebook.auth.usersession.FbUserSession r6 = r7.A02
            if (r6 == 0) goto Lcc
            com.facebook.messaging.users.displayname.EditDisplayNameEditText r1 = r7.A06
            if (r1 == 0) goto L3b
            boolean r0 = r1.A03
            if (r0 == 0) goto L3f
            android.widget.EditText r0 = r1.A00
            if (r0 != 0) goto L46
        L39:
            java.lang.String r3 = "familyNameEditText"
        L3b:
            p000X.C24750yX.A0O(r3)
            goto L14
        L3f:
            android.widget.EditText r0 = r1.A01
            if (r0 != 0) goto L46
        L43:
            java.lang.String r3 = "firstNameEditText"
            goto L3b
        L46:
            java.lang.String r2 = p000X.AbstractC22356AkH.A0p(r0)
            com.facebook.messaging.users.displayname.EditDisplayNameEditText r1 = r7.A06
            if (r1 == 0) goto L3b
            boolean r0 = r1.A03
            if (r0 == 0) goto L57
            android.widget.EditText r0 = r1.A01
            if (r0 != 0) goto L5c
            goto L43
        L57:
            android.widget.EditText r0 = r1.A00
            if (r0 != 0) goto L5c
            goto L39
        L5c:
            java.lang.String r5 = p000X.AbstractC22356AkH.A0p(r0)
            p000X.C18P.A1I(r2, r5)
            r0 = 84
            X.2vo r3 = p000X.C64352vo.A00(r0)
            X.067 r1 = com.facebook.graphql.calls.GraphQlCallInput.A02
            java.lang.String r0 = "first_name"
            X.06T r2 = p000X.AbstractC93734aB.A0Q(r1, r2, r0)
            java.lang.String r0 = "last_name"
            p000X.C06T.A00(r2, r5, r0)
            java.lang.String r1 = "input"
            com.facebook.graphql.query.GraphQlQueryParamSet r0 = r3.A00
            com.facebook.graphql.query.GraphQlQueryParamSet.A00(r2, r0, r1)
            X.3wt r3 = p000X.C84793wt.A00(r3)
            X.1OB r2 = p000X.C1O9.A02(r6)
            r0 = 612618412962237(0x22d2c56e331bd, double:3.02673711854427E-309)
            p000X.AbstractC93734aB.A1N(r3, r0)
            X.3yD r0 = r2.A03(r3)
            X.2AH r2 = p000X.AbstractC119455kA.A00(r0)
            r0 = 48
            X.Ald r1 = new X.Ald
            r1.<init>(r4, r0)
            r0 = 64
            X.ECW r1 = p000X.ECW.A01(r1, r0)
            java.util.concurrent.Executor r0 = r4.A03
            X.2AH r0 = p000X.C2AA.A02(r1, r2, r0)
            r7.A0B = r0
            X.GPW r1 = r7.A07
            if (r1 != 0) goto Lb2
            java.lang.String r0 = "editProfileLogger"
            goto L11
        Lb2:
            java.lang.String r0 = "edit_name_preview_started"
            p000X.GPW.A01(r1, r0)
            X.18w r0 = r7.A0E
            X.5LB r3 = p000X.ECH.A0d(r0)
            com.google.common.util.concurrent.ListenableFuture r2 = r7.A0B
            r0 = 11
            X.ED5 r1 = new X.ED5
            r1.<init>(r7, r0)
            java.lang.String r0 = "change_name_preview"
            r3.A04(r1, r2, r0)
            return
        Lcc:
            java.lang.IllegalStateException r0 = p000X.AnonymousClass001.A0O()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.messaging.users.displayname.ChangeDisplayNameSettingsFragment.A01(com.facebook.messaging.users.displayname.ChangeDisplayNameSettingsFragment):void");
    }

    public static final void A02(ChangeDisplayNameSettingsFragment changeDisplayNameSettingsFragment, Throwable th) {
        String string = changeDisplayNameSettingsFragment.getString(2132023212);
        String string2 = changeDisplayNameSettingsFragment.getString(2132029019);
        GraphQLError graphQLErrorFromException = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(th);
        if (graphQLErrorFromException != null) {
            string = graphQLErrorFromException.summary;
            string2 = graphQLErrorFromException.description;
        }
        C23061AwO c23061AwOA0V = AbstractC22355AkG.A0V(changeDisplayNameSettingsFragment, AbstractC22358AkJ.A0l());
        c23061AwOA0V.A0P(string);
        c23061AwOA0V.A0J(string2);
        c23061AwOA0V.A0A(null);
        c23061AwOA0V.A03();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = C18P.A0L(this);
        this.A08 = (C32913Feg) AbstractC165617oR.A0l(this, 100443);
        this.A03 = AbstractC22359AkK.A0J();
        this.A0A = (InputMethodManager) AbstractC22356AkH.A0l(this, 131209);
        this.A07 = (GPW) AbstractC272018e.A05(100525);
        this.A09 = ECI.A19();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1835434172);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e010e, viewGroup, false);
        C0DX.A08(1547638993, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1319831674);
        super.onDestroy();
        ECH.A0d(this.A0E).A02();
        C0DX.A08(445025763, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0055  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        EditText editText;
        EditText editText2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A06 = (EditDisplayNameEditText) view.requireViewById(R.id._name_removed__res_0x7f0b0741);
        this.A01 = (TextView) view.requireViewById(R.id._name_removed__res_0x7f0b042e);
        this.A00 = (TextView) view.requireViewById(R.id._name_removed__res_0x7f0b042c);
        User userA0Y = C18P.A0Y();
        EditDisplayNameEditText editDisplayNameEditText = this.A06;
        String str = "editDisplayNameEditText";
        if (editDisplayNameEditText != null) {
            editDisplayNameEditText.A02 = new C33954Fyn(this);
            Name name = userA0Y.A0a;
            String str2 = name.firstName;
            String str3 = name.lastName;
            if (editDisplayNameEditText.A03) {
                editText = editDisplayNameEditText.A00;
                if (editText == null) {
                    str = "familyNameEditText";
                }
            } else {
                editText = editDisplayNameEditText.A01;
                if (editText == null) {
                    str = "firstNameEditText";
                }
            }
            editText.setText(str2);
            if (editDisplayNameEditText.A03) {
                editText2 = editDisplayNameEditText.A01;
                if (editText2 == null) {
                }
            } else {
                editText2 = editDisplayNameEditText.A00;
                if (editText2 == null) {
                }
            }
            editText2.setText(str3);
            EOH eoh = new EOH(C0DE.A0A(requireContext(), R.attr._name_removed__res_0x7f04023a).get(), this, 5);
            C0DK c0dkA0H = AbstractC165637oT.A0H(requireContext());
            c0dkA0H.A02(2132021924);
            c0dkA0H.A06(eoh, AbstractC44809L6o.A00(37), getString(2132021923), 33);
            TextView textView = this.A01;
            str = "nameChangeNoticeTextView";
            if (textView != null) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                TextView textView2 = this.A01;
                if (textView2 != null) {
                    textView2.setText(c0dkA0H.A00());
                    TextView textView3 = this.A00;
                    if (textView3 != null) {
                        ViewOnClickListenerC34509Gah.A02(textView3, this, 12);
                        return;
                    }
                    str = "changeNameButton";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
