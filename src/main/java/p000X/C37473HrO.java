package p000X;

import android.app.Application;
import android.content.res.Resources;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.orca.R;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.PromptParams;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.HrO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37473HrO extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public AnonymousClass473 A01;
    public C41805Jnw A02;
    public C41854JqZ A03;
    public C42000JtW A04;
    public JYL A05;
    public ImagineCreateParams A06;
    public Function2 A07;

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) throws Resources.NotFoundException {
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        JYL jyl = this.A05;
        ImagineCreateParams imagineCreateParams = this.A06;
        C41805Jnw c41805Jnw = this.A02;
        C41854JqZ c41854JqZ = this.A03;
        C42000JtW c42000JtW = this.A04;
        Function2 function2 = this.A07;
        C18P.A1I(application, anonymousClass473);
        C18O.A1M(jyl, 3, imagineCreateParams);
        C24750yX.A0G(c41805Jnw, 5);
        AbstractC22361AkM.A0z(6, c41854JqZ, c42000JtW, function2);
        C37456Hr1 c37456Hr1 = new C37456Hr1(application);
        c37456Hr1.A00 = application;
        c37456Hr1.A01 = anonymousClass473;
        c37456Hr1.A05 = jyl;
        c37456Hr1.A06 = imagineCreateParams;
        c37456Hr1.A02 = c41805Jnw;
        c37456Hr1.A03 = c41854JqZ;
        c37456Hr1.A04 = c42000JtW;
        c37456Hr1.A09 = function2;
        c37456Hr1.A07 = C18N.A0t(application, 2132026528);
        String[] stringArray = application.getResources().getStringArray(R.array._name_removed__res_0x7f030031);
        C24750yX.A0C(stringArray);
        int length = stringArray.length;
        ArrayList arrayListA0u = AnonymousClass001.A0u(length);
        for (int i = 0; i < length; i++) {
            AbstractC36441HSw.A0m(arrayListA0u, stringArray, i);
        }
        c37456Hr1.A08 = arrayListA0u;
        C42812KMj c42812KMj = C42812KMj.A00;
        String strA01 = AbstractC41824JoH.A01(c37456Hr1.A00, c37456Hr1.A06);
        PromptParams promptParams = c37456Hr1.A06.A09;
        boolean z = promptParams != null ? promptParams.A02 : false;
        AbstractC22360AkL.A1N(c42812KMj, strA01);
        JZF jzf = new JZF();
        jzf.A00 = c42812KMj;
        jzf.A01 = null;
        jzf.A02 = strA01;
        jzf.A03 = z;
        C0VW c0vwA11 = AbstractC22355AkG.A11(jzf);
        c37456Hr1.A0A = c0vwA11;
        c37456Hr1.A0B = AbstractC22352AkD.A0z(c0vwA11);
        AbstractC42681u7.A02(null, null, new C43335Kdc(c37456Hr1, null, 5), ViewModelKt.getViewModelScope(c37456Hr1), 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37456Hr1;
    }
}
