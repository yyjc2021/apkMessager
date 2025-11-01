package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27976DGy implements ViewModelProvider.Factory {
    public final long A00;
    public final Application A01;
    public final FbUserSession A02;
    public final ThreadKey A03;
    public final Function0 A04;

    @NeverInline
    public C27976DGy(Application application, FbUserSession fbUserSession, ThreadKey threadKey, Function0 function0, long j) {
        C18Q.A0W(application, fbUserSession, threadKey);
        this.A01 = application;
        this.A02 = fbUserSession;
        this.A03 = threadKey;
        this.A00 = j;
        this.A04 = function0;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        Application application = this.A01;
        FbUserSession fbUserSession = this.A02;
        ThreadKey threadKey = this.A03;
        long j = this.A00;
        Function0 function0 = this.A04;
        C24750yX.A0G(function0, 4);
        C23139Axq c23139Axq = new C23139Axq();
        c23139Axq.A01 = application;
        c23139Axq.A02 = fbUserSession;
        c23139Axq.A04 = threadKey;
        c23139Axq.A00 = j;
        c23139Axq.A0A = function0;
        c23139Axq.A05 = (C2JA) C272118f.A01(68515);
        c23139Axq.A07 = C18P.A0i();
        c23139Axq.A06 = (C2AU) C1C7.A02(null, fbUserSession, 68535);
        Integer num = C0RG.A0C;
        c23139Axq.A08 = AnonymousClass016.A00(num, new C22443Alj(c23139Axq, 30));
        String string = application.getString(2132034532);
        BR9 br9 = new BR9();
        br9.A04 = false;
        br9.A03 = string;
        br9.A02 = null;
        br9.A00 = 0;
        br9.A01 = null;
        C0VW c0vwA11 = AbstractC22355AkG.A11(br9);
        c23139Axq.A0D = c0vwA11;
        c23139Axq.A0G = c0vwA11;
        C0VW c0vwA10 = AbstractC22352AkD.A10(new C23917BQu(0L, 0));
        c23139Axq.A0C = c0vwA10;
        c23139Axq.A0F = c0vwA10;
        C0VW c0vwA102 = AbstractC22352AkD.A10(new C23961BSy(false, 9));
        c23139Axq.A0B = c0vwA102;
        c23139Axq.A0E = c0vwA102;
        c23139Axq.A03 = C273318u.A00(83152);
        c23139Axq.A09 = AnonymousClass016.A00(num, new C22443Alj(c23139Axq, 31));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23139Axq;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }
}
