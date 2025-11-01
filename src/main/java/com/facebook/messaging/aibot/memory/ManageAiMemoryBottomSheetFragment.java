package com.facebook.messaging.aibot.memory;

import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.memory.model.MemoryData;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22362AkN;
import p000X.AbstractC22363AkO;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BSU;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0WC;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C22782ArZ;
import p000X.C23137Axo;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29676DwV;
import p000X.C34781ei;
import p000X.C4TK;
import p000X.InterfaceC34511e5;
import p000X.InterfaceC875145m;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class ManageAiMemoryBottomSheetFragment extends BaseMigBottomSheetDialogFragment implements InterfaceC34511e5 {
    public LithoView A00;
    public MigColorScheme A01;
    public InterfaceC875145m A03;
    public String A04;
    public boolean A05;
    public final C0K4 A07;
    public final C273418w A06 = C273318u.A00(147670);
    public final C34781ei A08 = AbstractC22359AkK.A0U();
    public boolean A02 = true;

    public ManageAiMemoryBottomSheetFragment() {
        C22782ArZ c22782ArZA01 = C22782ArZ.A01(this, 32);
        C0K4 c0k4A00 = C22782ArZ.A00(C0RG.A0C, C22782ArZ.A01(this, 29), 30);
        this.A07 = AbstractC22352AkD.A0C(C22782ArZ.A01(c0k4A00, 31), c22782ArZA01, C29676DwV.A00(c0k4A00, null, 34), AbstractC93734aB.A1G(C23137Axo.class));
    }

    public static final ArrayList A06(String str) throws JSONException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        JSONArray jSONArray = new JSONArray(str);
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String string = jSONObject.getString("fact_id");
            String string2 = jSONObject.getString("fact_string");
            C24750yX.A0F(string);
            C24750yX.A0F(string2);
            C18P.A1I(string, string2);
            MemoryData memoryData = new MemoryData();
            memoryData.A00 = string;
            memoryData.A01 = string2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(memoryData);
        }
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC34511e5
    public void Cxn(InterfaceC875145m interfaceC875145m) {
        C24750yX.A0G(interfaceC875145m, 0);
        this.A03 = interfaceC875145m;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0067  */
    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) throws JSONException {
        Object value;
        BSU bsu;
        Object value2;
        BSU bsu2;
        Object value3;
        BSU bsu3;
        int iA02 = C0DX.A02(-2012950795);
        super.onCreate(bundle);
        this.A04 = requireArguments().getString("modifiedMemoriesData");
        this.A05 = requireArguments().getBoolean("finishActivityOnDismiss");
        this.A01 = AbstractC22362AkN.A0k(this);
        String str = this.A04;
        if (str != null) {
            C0K4 c0k4 = this.A07;
            C23137Axo c23137Axo = (C23137Axo) c0k4.getValue();
            List listA0M = AbstractC18130li.A0M(str, new char[]{'[', ']'}, 0);
            String strA0w = C18N.A0w(listA0M, 1);
            String strA0w2 = C18N.A0w(listA0M, 3);
            ArrayList arrayList = null;
            if (!AbstractC18130li.A0Q(strA0w)) {
                ArrayList arrayListA06 = A06(AbstractC10760Rg.A0O(strA0w, '[', ']'));
                if (arrayListA06.isEmpty()) {
                    arrayListA06 = null;
                }
                if (!AbstractC18130li.A0Q(strA0w2)) {
                    ArrayList arrayListA062 = A06(AbstractC10760Rg.A0O(strA0w2, '[', ']'));
                    if (!arrayListA062.isEmpty()) {
                        arrayList = arrayListA062;
                    }
                }
                if (arrayListA06 != null) {
                    C0WC c0wc = c23137Axo.A02;
                    do {
                        value3 = c0wc.getValue();
                        bsu3 = (BSU) value3;
                    } while (!c0wc.AH4(value3, BSU.A01(bsu3.A00, bsu3.A01, bsu3.A04, arrayListA06, bsu3.A03, bsu3.A05, bsu3.A06)));
                }
                if (arrayList != null) {
                    C0WC c0wc2 = c23137Axo.A02;
                    do {
                        value2 = c0wc2.getValue();
                        bsu2 = (BSU) value2;
                    } while (!c0wc2.AH4(value2, BSU.A01(bsu2.A00, bsu2.A01, bsu2.A04, bsu2.A02, arrayList, bsu2.A05, bsu2.A06)));
                }
                C23137Axo c23137Axo2 = (C23137Axo) c0k4.getValue();
                String strA00 = C4TK.A00(str);
                if (strA00 != null) {
                    C0WC c0wc3 = c23137Axo2.A02;
                    do {
                        value = c0wc3.getValue();
                        bsu = (BSU) value;
                    } while (!c0wc3.AH4(value, BSU.A00(bsu, bsu.A00, strA00, bsu.A05, bsu.A06)));
                }
            }
        }
        C0DX.A08(671475285, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        if (this.A02) {
            C273418w.A0G(this.A06);
            FbUserSession fbUserSession = this.fbUserSession;
            AbstractC22363AkO.A1I(C18O.A0A(AbstractC22354AkF.A04(fbUserSession, 0), "memory_updated_bottomsheet_closed"), C24750yX.areEqual(((BSU) C23137Axo.A00(this.A07)).A01, C34781ei.A0E(this.fbUserSession)));
        }
        if (this.A05) {
            AbstractC22353AkE.A1B(this);
        }
    }
}
