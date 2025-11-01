package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class EVR extends C62082rd {
    public static final String __redex_internal_original_name = "OrderHistoryFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public C145216qE A02;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Bundle bundle2;
        String string;
        Bundle bundle3;
        int i;
        int i2;
        String[] strArr;
        BitSet bitSetA16;
        FEY fey;
        this.A00 = C18P.A0L(this);
        Context context = getContext();
        if (context == null || (bundle2 = this.mArguments) == null || (string = bundle2.getString("order_history_type")) == null || (bundle3 = this.mArguments) == null) {
            return;
        }
        long j = bundle3.getLong("consumer_id");
        String strA01 = AbstractC069208n.A01(new C08O(EVR.class).A00);
        C24750yX.A0F(strA01);
        LoggingConfiguration loggingConfigurationA00 = LoggingConfiguration.A00(strA01).A00();
        this.A02 = (C145216qE) AbstractC272018e.A05(49372);
        if (string.equals("thread")) {
            Bundle bundle4 = this.mArguments;
            if (bundle4 == null) {
                return;
            }
            long j2 = bundle4.getLong("page_id");
            FEZ fez = new FEZ();
            ((C4N1) fez).A00 = context.getApplicationContext();
            i = 2;
            i2 = 1;
            strArr = new String[]{"pageId", "userId"};
            bitSetA16 = ECG.A16(2);
            fez.A00 = String.valueOf(j2);
            bitSetA16.set(0);
            fez.A01 = String.valueOf(j);
            fey = fez;
        } else {
            if (!string.equals("user_inbox")) {
                return;
            }
            FEY fey2 = new FEY();
            ((C4N1) fey2).A00 = context.getApplicationContext();
            i = 1;
            i2 = 0;
            strArr = new String[]{"userId"};
            bitSetA16 = ECG.A16(1);
            fey2.A00 = String.valueOf(j);
            fey = fey2;
        }
        bitSetA16.set(i2);
        AbstractC120205lZ.A00(bitSetA16, strArr, i);
        C145216qE c145216qE = this.A02;
        if (c145216qE == null) {
            C24750yX.A0O("dataFetchHelper");
            throw C0RU.createAndThrow();
        }
        c145216qE.A05(this, loggingConfigurationA00, fey);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
    
        if (r1 == null) goto L15;
     */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        String string;
        C145216qE c145216qE;
        int iA02 = C0DX.A02(-965768291);
        int i2 = 0;
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        Context context = getContext();
        LithoView lithoViewA00 = null;
        if (context == null) {
            i = -1557822980;
        } else {
            Bundle bundle2 = this.mArguments;
            if (bundle2 == null || (string = bundle2.getString("order_history_type")) == null) {
                i = 1438807161;
            } else {
                MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
                C29673DwS c29673DwS = new C29673DwS(this, 2);
                if (string.equals("thread")) {
                    c145216qE = this.A02;
                } else if (string.equals("user_inbox")) {
                    c145216qE = this.A02;
                    if (c145216qE != null) {
                        i2 = 1;
                        lithoViewA00 = c145216qE.A00(new Gzj(this, migColorSchemeA0Y, c29673DwS, i2));
                    }
                    C24750yX.A0O("dataFetchHelper");
                    throw C0RU.createAndThrow();
                }
                i = -725416479;
            }
        }
        C0DX.A08(i, iA02);
        return lithoViewA00;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
    }
}
