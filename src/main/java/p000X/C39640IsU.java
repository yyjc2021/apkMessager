package p000X;

import android.os.Bundle;
import android.view.View;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import kotlin.jvm.functions.Function0;

/* renamed from: X.IsU */
/* loaded from: classes8.dex */
public final class C39640IsU extends AbstractC39424Ioo {
    public static final String __redex_internal_original_name = "AiStudioHomeLauncherFragment";
    public InterfaceC44563Kyj A00;
    public final C0K4 A01;
    public final C0K4 A02;
    public final C0K4 A03;
    public final C0K4 A04;

    public C39640IsU() {
        C43759Kkh c43759KkhA01 = C43759Kkh.A01(this, 29);
        Integer num = C0RG.A0C;
        this.A03 = C43759Kkh.A00(num, c43759KkhA01, 31);
        this.A01 = C43759Kkh.A00(num, C43759Kkh.A01(this, 27), 32);
        this.A02 = C43759Kkh.A00(num, C43759Kkh.A01(this, 28), 33);
        this.A04 = C43759Kkh.A00(num, C43759Kkh.A01(this, 30), 34);
    }

    @Override // p000X.AbstractC39424Ioo
    public void A0H(Function0 function0) {
        InterfaceC44563Kyj interfaceC44563Kyj = this.A00;
        if (interfaceC44563Kyj != null) {
            interfaceC44563Kyj.AGF();
        } else {
            super.A0H(function0);
        }
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C0A7 c0a7A0H;
        Class cls;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        int iOrdinal = ((AiStudioHomeParams) this.A03.getValue()).A04.ordinal();
        if (iOrdinal == 0 || iOrdinal == 2 || iOrdinal == 3) {
            c0a7A0H = AbstractC22360AkL.A0H(this);
            cls = C39627IsH.class;
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            c0a7A0H = AbstractC22360AkL.A0H(this);
            cls = C39620IsA.class;
        }
        AbstractC36439HSu.A16(null, c0a7A0H, cls);
    }
}
