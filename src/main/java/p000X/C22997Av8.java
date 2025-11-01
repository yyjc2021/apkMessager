package p000X;

import android.view.View;
import com.facebook.messaging.business.share.model.MessengerPlatformExtensibleShareContentFields;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: X.Av8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22997Av8 extends C45I {

    /* renamed from: $t */
    public final int f1032$t;
    public final Object A00;
    public final Object A01;

    public C22997Av8(Object obj, Object obj2, int i) {
        this.f1032$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        switch (this.f1032$t) {
            case 0:
                C99H c99h = (C99H) obj;
                EA4 ea4 = (EA4) this.A00;
                if (c99h == null) {
                    ea4.C4R();
                    C273418w.A06(((C22991Av2) this.A01).A02).DBI("PlatformLandingPageLoader", "GraphQL request returns empty result");
                    break;
                } else {
                    ea4.CXm(c99h);
                    break;
                }
            case 1:
                C27291Cs5 c27291Cs5 = (C27291Cs5) this.A01;
                C273418w.A0G(c27291Cs5.A03.A01);
                MessengerPlatformExtensibleShareContentFields messengerPlatformExtensibleShareContentFields = c27291Cs5.A01;
                ImmutableList immutableListM411of = ImmutableList.m411of((Object) c27291Cs5.A02.toString());
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(2146));
                if (c62112rgA0A.isSampled()) {
                    AbstractC26298Cb7.A00(c62112rgA0A, messengerPlatformExtensibleShareContentFields);
                    c62112rgA0A.A7u("thread_ids", immutableListM411of);
                    c62112rgA0A.Beo();
                    break;
                }
                break;
            default:
                Collection collection = (Collection) obj;
                C24750yX.A0G(collection, 0);
                GeneratedThemeCreationFragment generatedThemeCreationFragment = (GeneratedThemeCreationFragment) this.A01;
                ArrayList arrayListA0g = AbstractC12100Xa.A0g(GeneratedThemeCreationFragment.A09(generatedThemeCreationFragment));
                arrayListA0g.addAll(collection);
                GeneratedThemeCreationFragment.A0D((View) this.A00, generatedThemeCreationFragment, AbstractC16950jO.A1N(arrayListA0g));
                break;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        switch (this.f1032$t) {
            case 0:
                C24750yX.A0G(th, 0);
                C273418w.A06(((C22991Av2) this.A01).A02).softReport("PlatformLandingPageLoader", th);
                break;
            case 1:
                ((C0NH) ((C27107Coy) this.A00).A00.get()).softReport("PlatformWebviewShareMutator", "Can't get request mutation result", th);
                C27291Cs5 c27291Cs5 = (C27291Cs5) this.A01;
                C24750yX.A0G(th, 0);
                C273418w.A0G(c27291Cs5.A03.A01);
                MessengerPlatformExtensibleShareContentFields messengerPlatformExtensibleShareContentFields = c27291Cs5.A01;
                String strA1C = AbstractC10760Rg.A1C("mutation_failed: ", th);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1255));
                if (c62112rgA0A.isSampled()) {
                    AbstractC26298Cb7.A00(c62112rgA0A, messengerPlatformExtensibleShareContentFields);
                    c62112rgA0A.A7f("errorMessage", strA1C);
                    c62112rgA0A.Beo();
                    break;
                }
                break;
            default:
                GeneratedThemeCreationFragment generatedThemeCreationFragment = (GeneratedThemeCreationFragment) this.A01;
                GeneratedThemeCreationFragment.A0D((View) this.A00, generatedThemeCreationFragment, GeneratedThemeCreationFragment.A09(generatedThemeCreationFragment));
                break;
        }
    }
}
