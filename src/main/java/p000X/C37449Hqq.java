package p000X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Hqq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37449Hqq extends AndroidViewModel {
    public Application A00;
    public AnonymousClass473 A01;
    public C41805Jnw A02;
    public C41854JqZ A03;
    public C42000JtW A04;
    public ImagineGenerationImageRepository A05;
    public ImagineCreateParams A06;
    public C40267J7i A07;
    public Function0 A08;
    public Function1 A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public InterfaceC880948m A0D;
    public C0WC A0E;
    public C0WF A0F;

    public static final void A00(C37449Hqq c37449Hqq) {
        if (c37449Hqq.A0D.BV1()) {
            c37449Hqq.A0D.ADv(null);
        }
        ImagineGenerationImageRepository imagineGenerationImageRepository = c37449Hqq.A05;
        ImagineCreateParams imagineCreateParams = c37449Hqq.A06;
        boolean z = !imagineCreateParams.A0Y;
        AnonymousClass473 anonymousClass473 = c37449Hqq.A01;
        boolean zA02 = AbstractC41824JoH.A02(anonymousClass473, imagineCreateParams);
        C24750yX.A0G(anonymousClass473, 0);
        C1BN.A0A();
        boolean zA1X = C18N.A1X(C1CO.A08(), 36324217755096467L);
        C1BN.A0A();
        boolean zA1X2 = C18N.A1X(C1CO.A08(), 36324217755030930L);
        C1BN.A0A();
        c37449Hqq.A0D = imagineGenerationImageRepository.A06(null, zA02, zA1X2, zA1X, z, C18N.A1X(C1CO.A08(), 36324217756079519L));
    }
}
