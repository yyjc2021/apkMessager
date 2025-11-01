package com.facebook.messaging.montage.viewer;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C0DB;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C145666r4;
import p000X.C18N;
import p000X.C18O;
import p000X.C19p;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C27801Bb;
import p000X.C34365GKb;
import p000X.C470625d;
import p000X.ECE;
import p000X.EnumC143056mU;
import p000X.F1X;

/* loaded from: classes3.dex */
public class MontageViewerActivity extends FbFragmentActivity {
    public final C0M4 A00 = C271818c.A00(67856);
    public final C0M4 A03 = C271818c.A00(65727);
    public final C0M4 A01 = new C27801Bb(this, 65901);
    public final C0M4 A02 = new C27801Bb(this, 68269);
    public final C0M4 A05 = new C271918d(this, 82787);
    public final C0M4 A04 = C271818c.A00(66011);

    public static Intent A1A(Context context, Message message, MontageBucketPreview montageBucketPreview, EnumC143056mU enumC143056mU, String str) {
        Preconditions.checkNotNull(montageBucketPreview);
        return C18N.A0E(context, MontageViewerActivity.class).putExtra("montage_thread_info", montageBucketPreview).putExtra("launch_source", enumC143056mU).putExtra("redirect_after_play_queue", false).putExtra("montage_message", message).putExtra("open_seen_by_list_on_load", false).putExtra("montage_reaction", str);
    }

    public static Intent A1B(Context context, EnumC143056mU enumC143056mU, List list) {
        return C18N.A0E(context, MontageViewerActivity.class).putStringArrayListExtra("bucket_ids", new ArrayList<>(list)).putExtra("launch_source", enumC143056mU).putExtra("redirect_after_play_queue", C18O.A1W(enumC143056mU, EnumC143056mU.A0K));
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        C34365GKb c34365GKbA02;
        super.A31(bundle);
        Window window = getWindow();
        if (window != null) {
            window.getDecorView().setSystemUiVisibility(4);
        }
        Intent intent = getIntent();
        EnumC143056mU enumC143056mU = (EnumC143056mU) intent.getSerializableExtra("launch_source");
        Message message = (Message) intent.getParcelableExtra("montage_message");
        FbUserSession fbUserSessionA03 = ((C19p) this.A04.get()).A03(this);
        boolean booleanExtra = intent.getBooleanExtra("open_seen_by_list_on_load", false);
        String stringExtra = intent.getStringExtra("montage_reaction");
        F1X f1x = new F1X(intent, fbUserSessionA03, this);
        String strA00 = ECE.A00(183);
        if (message == null) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("bucket_ids");
            if (C0DB.A01(stringArrayListExtra)) {
                C0NH c0nhA0I = C18N.A0I(this.A03);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("No bucket ids passed to montage viewer activity. Intent = ");
                c0nhA0I.DBR("MontageViewerActivity", AnonymousClass001.A0b(getIntent(), sbA0k));
                finish();
                return;
            }
            C145666r4 c145666r4 = (C145666r4) this.A05.get();
            if (enumC143056mU == null) {
                enumC143056mU = EnumC143056mU.A0X;
            }
            c34365GKbA02 = c145666r4.A02(fbUserSessionA03, enumC143056mU);
            Preconditions.checkNotNull(stringArrayListExtra);
            c34365GKbA02.A0K = stringArrayListExtra;
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra("montage_thread_info");
            if (parcelableExtra == null) {
                return;
            }
            C145666r4 c145666r42 = (C145666r4) this.A05.get();
            if (enumC143056mU == null) {
                enumC143056mU = EnumC143056mU.A0X;
            }
            c34365GKbA02 = c145666r42.A02(fbUserSessionA03, enumC143056mU);
            c34365GKbA02.A0L = ImmutableList.m411of((Object) parcelableExtra);
            c34365GKbA02.A0J = message.A1f;
            c34365GKbA02.A0F = message.A1q;
        }
        c34365GKbA02.A0N = booleanExtra;
        if (stringExtra == null) {
            stringExtra = "";
        }
        c34365GKbA02.A0C = stringExtra;
        c34365GKbA02.A09 = f1x;
        C34365GKb.A01(null, BH4(), c34365GKbA02, strA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(-1336524359);
        super.onPause();
        WeakReference weakReference = C470625d.A00;
        C470625d.A00 = new WeakReference(null);
        C0DX.A07(1517494147, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-424921919);
        super.onResume();
        WeakReference weakReference = C470625d.A00;
        C470625d.A00 = new WeakReference(this);
        C0DX.A07(939372840, iA00);
    }
}
