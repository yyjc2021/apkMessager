package com.facebook.messaging.aibot.botpicker.ugcbot.inthreadaibotediting;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC26264CaZ;
import p000X.B5T;
import p000X.B5V;
import p000X.C03R;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C29676DwV;
import p000X.C29683Dwc;
import p000X.C2ON;
import p000X.C41161r5;
import p000X.CK3;
import p000X.DI4;

/* loaded from: classes6.dex */
public final class InThreadAiBotEditingActivity extends FbFragmentActivity {
    public C41161r5 A00;
    public final C0K4 A01 = AbstractC22352AkD.A0C(C29683Dwc.A01(this, 11), C29683Dwc.A01(this, 12), C29676DwV.A00(this, null, 5), AbstractC22355AkG.A10());

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        c41161r5.A06();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007d  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        String stringExtra;
        C41161r5 c41161r5;
        Fragment b5t;
        String str;
        Bundle bundleA0G;
        super.A31(bundle);
        this.A00 = C41161r5.A03(AbstractC22357AkI.A0E(this), BH4(), new DI4(this, 0), false);
        CK3 ck3A00 = AbstractC26264CaZ.A00(getIntent().getStringExtra("InThreadAiBotEditingActivity.fragment_type"));
        if (ck3A00 == null || (stringExtra = getIntent().getStringExtra("InThreadAiBotEditingActivity.persona_id")) == null) {
            return;
        }
        boolean booleanExtra = getIntent().getBooleanExtra("InThreadAiBotEditingActivity.should_focus_cursor", false);
        AbstractC22353AkE.A0Z(this.A01).A0O(stringExtra);
        if (ck3A00 == CK3.A02) {
            c41161r5 = this.A00;
            if (c41161r5 != null) {
                C2ON c2on = C2ON.A0W;
                C03R c03r = new C03R("", "");
                b5t = new B5V();
                bundleA0G = C18N.A0G();
                bundleA0G.putSerializable("UgcKnowledgeItemEditFlowFragment.entry_point", c2on);
                bundleA0G.putInt("UgcKnowledgeItemEditFlowFragment.index", -1);
                bundleA0G.putSerializable("UgcKnowledgeItemEditFlowFragment.initial_dialogue", c03r);
                bundleA0G.putBoolean("UgcKnowledgeItemEditFlowFragment.is_advanced_settings", false);
                if (stringExtra.length() != 0) {
                    bundleA0G.putString("UgcKnowledgeItemEditFlowFragment.persona_id", stringExtra);
                }
                b5t.setArguments(bundleA0G);
                str = B5V.__redex_internal_original_name;
            }
            C24750yX.A0O("contentViewManager");
            throw C0RU.createAndThrow();
        }
        CK3 ck3 = CK3.A04;
        c41161r5 = this.A00;
        if (ck3A00 == ck3) {
            if (c41161r5 != null) {
                C2ON c2on2 = C2ON.A0W;
                b5t = new B5V();
                bundleA0G = C18N.A0G();
                bundleA0G.putSerializable("UgcKnowledgeItemEditFlowFragment.entry_point", c2on2);
                bundleA0G.putInt("UgcKnowledgeItemEditFlowFragment.index", -1);
                bundleA0G.putString("UgcKnowledgeItemEditFlowFragment.initial_instruction", "");
                bundleA0G.putBoolean("UgcKnowledgeItemEditFlowFragment.is_advanced_settings", false);
                if (stringExtra.length() != 0) {
                }
                b5t.setArguments(bundleA0G);
                str = B5V.__redex_internal_original_name;
            }
        } else if (c41161r5 != null) {
            C2ON c2on3 = C2ON.A0W;
            String strName = ck3A00.name();
            b5t = new B5T();
            Bundle bundleA0G2 = C18N.A0G();
            bundleA0G2.putSerializable("UgcConversationSelectionFragment.entry_point", c2on3);
            bundleA0G2.putString("UgcConversationSelectionFragment.persona_id", stringExtra);
            if (strName != null) {
                bundleA0G2.putString("UgcConversationSelectionFragment.fragment_type", strName);
            }
            bundleA0G2.putBoolean("UgcConversationSelectionFragment.should_focus_cursor", booleanExtra);
            b5t.setArguments(bundleA0G2);
            str = B5T.__redex_internal_original_name;
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
        AbstractC22352AkD.A18(b5t, c41161r5, str);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        if (c41161r5.A07()) {
            return;
        }
        super.onBackPressed();
    }
}
