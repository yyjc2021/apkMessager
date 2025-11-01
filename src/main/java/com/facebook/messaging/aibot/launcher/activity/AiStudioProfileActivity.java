package com.facebook.messaging.aibot.launcher.activity;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.io.Serializable;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22364AkP;
import p000X.B5X;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C23357B5d;
import p000X.C24750yX;
import p000X.C27384Cu1;
import p000X.C2ON;
import p000X.C41161r5;
import p000X.C75;
import p000X.Cu0;
import p000X.DI4;
import p000X.EnumC25885CIf;

/* loaded from: classes6.dex */
public final class AiStudioProfileActivity extends FbFragmentActivity {
    public C41161r5 A00;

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

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        Integer num;
        String str;
        super.A31(bundle);
        this.A00 = C41161r5.A03(AbstractC22357AkI.A0E(this), BH4(), new DI4(this, 1), false);
        String stringExtra = getIntent().getStringExtra("AiStudioProfileActivity.fragment_type");
        Integer[] numArrA1b = AbstractC22354AkF.A1b();
        int length = numArrA1b.length;
        int i = 0;
        while (true) {
            if (i < length) {
                num = numArrA1b[i];
                switch (num.intValue()) {
                    case 1:
                        str = "AI_BOT_INSIGHTS";
                        break;
                    case 2:
                        str = "AI_BOT_REMIX";
                        break;
                    default:
                        str = "AI_BOT_EDIT_PROFILE";
                        break;
                }
                if (!str.equals(stringExtra)) {
                    i++;
                }
            } else {
                num = C0RG.A00;
            }
        }
        String stringExtra2 = getIntent().getStringExtra("AiStudioProfileActivity.persona_id");
        if (num == C0RG.A01) {
            String stringExtra3 = getIntent().getStringExtra("AiStudioProfileActivity.bot_name");
            Bundle bundleA0B = AbstractC22356AkH.A0B(this);
            ThreadKey threadKey = bundleA0B != null ? (ThreadKey) AbstractC22359AkK.A0x(bundleA0B.getParcelable("AiStudioProfileActivity.thread_key")) : null;
            C27384Cu1 c27384Cu1 = C75.A0A;
            C41161r5 c41161r5 = this.A00;
            if (c41161r5 != null) {
                c27384Cu1.A00(c41161r5, threadKey, stringExtra2, stringExtra3);
                return;
            }
        } else {
            Integer num2 = C0RG.A0C;
            Intent intent = getIntent();
            if (num == num2) {
                String stringExtra4 = intent.getStringExtra("AiStudioProfileActivity.bot_creator_name");
                C2ON c2on = C2ON.A08;
                C41161r5 c41161r52 = this.A00;
                if (c41161r52 != null) {
                    C23357B5d c23357B5d = new C23357B5d();
                    Bundle bundleA0G = C18N.A0G();
                    if (stringExtra4 != null) {
                        bundleA0G.putString("UGCRemixFragment.bot_creator_name", stringExtra4);
                    }
                    if (stringExtra2 != null) {
                        bundleA0G.putString("UGCRemixFragment.persona_id", stringExtra2);
                    }
                    AbstractC22364AkP.A0n(bundleA0G, c2on);
                    c23357B5d.setArguments(bundleA0G);
                    AbstractC22352AkD.A18(c23357B5d, c41161r52, C23357B5d.__redex_internal_original_name);
                    return;
                }
            } else {
                Serializable serializableExtra = intent.getSerializableExtra("AiStudioProfileActivity.entry_point");
                C24750yX.A0K(serializableExtra, "null cannot be cast to non-null type com.facebook.analytics.structuredlogger.enums.AIAgentEntryPoint");
                C2ON c2on2 = (C2ON) serializableExtra;
                String stringExtra5 = getIntent().getStringExtra("AiStudioProfileActivity.sub_action");
                Cu0 cu0 = B5X.A0A;
                C41161r5 c41161r53 = this.A00;
                if (c41161r53 != null) {
                    EnumC25885CIf enumC25885CIf = EnumC25885CIf.A03;
                    if (stringExtra2 == null) {
                        stringExtra2 = "";
                    }
                    cu0.A00(c2on2, c41161r53, enumC25885CIf, "", stringExtra2, C24750yX.areEqual(stringExtra5, "AiStudioProfileActivity.open_profile_image_editor"));
                    return;
                }
            }
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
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
