package com.facebook.messaging.wellbeing.plugins.ixt.evidencepicker;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22363AkO;
import p000X.AnonymousClass001;
import p000X.C03G;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0RU;
import p000X.C135276Vx;
import p000X.C19p;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28141DNr;
import p000X.C34568Gbf;
import p000X.C36624HaZ;
import p000X.HRJ;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC36265HLr;
import p000X.InterfaceC44543KyP;

@DebugMetadata(m488c = "com.facebook.messaging.wellbeing.plugins.ixt.evidencepicker.MSGBloksIXTEvidencePickerImplementation$evaluate$callback$1$onThreadPkFetched$1", m489f = "MSGBloksIXTEvidencePickerImplementation.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: com.facebook.messaging.wellbeing.plugins.ixt.evidencepicker.MSGBloksIXTEvidencePickerImplementation$evaluate$callback$1$onThreadPkFetched$1 */
/* loaded from: classes7.dex */
public final class C0182x7b90e3e7 extends C0NU implements Function2 {
    public final /* synthetic */ InterfaceC36265HLr $bloksScreenNavigationCallback;
    public final /* synthetic */ C36624HaZ $environment;
    public final /* synthetic */ String $evidenceType;
    public final /* synthetic */ C03G $fragment;
    public final /* synthetic */ HRJ $frxFragmentLauncher;
    public final /* synthetic */ String $headerSubtitle;
    public final /* synthetic */ String $headerTitle;
    public final /* synthetic */ String $navBarTitle;
    public final /* synthetic */ InterfaceC44543KyP $successCallback;
    public final /* synthetic */ ThreadKey $threadKey;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0182x7b90e3e7(InterfaceC36265HLr interfaceC36265HLr, HRJ hrj, ThreadKey threadKey, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, String str, String str2, String str3, String str4, InterfaceC09350Kg interfaceC09350Kg, C03G c03g) {
        super(2, interfaceC09350Kg);
        this.$frxFragmentLauncher = hrj;
        this.$fragment = c03g;
        this.$navBarTitle = str;
        this.$headerTitle = str2;
        this.$headerSubtitle = str3;
        this.$evidenceType = str4;
        this.$threadKey = threadKey;
        this.$bloksScreenNavigationCallback = interfaceC36265HLr;
        this.$successCallback = interfaceC44543KyP;
        this.$environment = c36624HaZ;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        HRJ hrj = this.$frxFragmentLauncher;
        C03G c03g = this.$fragment;
        String str = this.$navBarTitle;
        String str2 = this.$headerTitle;
        String str3 = this.$headerSubtitle;
        String str4 = this.$evidenceType;
        ThreadKey threadKey = this.$threadKey;
        return new C0182x7b90e3e7(this.$bloksScreenNavigationCallback, hrj, threadKey, this.$environment, this.$successCallback, str, str2, str3, str4, interfaceC09350Kg, c03g);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0182x7b90e3e7) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        HRJ hrj = this.$frxFragmentLauncher;
        Object obj2 = this.$fragment.element;
        if (obj2 == null) {
            C24750yX.A0O("fragment");
            throw C0RU.createAndThrow();
        }
        Fragment fragment = (Fragment) obj2;
        String str = this.$navBarTitle;
        String str2 = this.$headerTitle;
        String str3 = this.$headerSubtitle;
        String str4 = this.$evidenceType;
        ThreadKey threadKey = this.$threadKey;
        InterfaceC36265HLr interfaceC36265HLr = this.$bloksScreenNavigationCallback;
        C28141DNr c28141DNr = new C28141DNr(this.$environment, this.$successCallback);
        C135276Vx c135276Vx = (C135276Vx) hrj;
        C24750yX.A0I(fragment, str);
        AbstractC22363AkO.A1V(str2, str3, str4, threadKey, interfaceC36265HLr);
        LiveData liveDataAU7 = AbstractC22359AkK.A0Z().AU7(threadKey);
        FbUserSession fbUserSession = C19p.A07;
        liveDataAU7.observe(fragment.getViewLifecycleOwner(), new C34568Gbf(fragment, liveDataAU7, C273418w.A04(c135276Vx.A04), interfaceC36265HLr, c28141DNr, c135276Vx, threadKey, str4, str2, str3));
        return C0Es.A00;
    }
}
