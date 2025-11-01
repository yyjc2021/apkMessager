package com.facebook.base.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.common.dextricks.Constants;
import com.facebook.messenger.splashscreen.MessengerSplashScreenActivity;
import java.util.ArrayList;
import java.util.Random;
import p000X.AnonymousClass001;
import p000X.C07A;
import p000X.C0DX;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class RedirectHackActivity extends Activity {
    public long A00;
    public Bundle A01;
    public ArrayList A02;
    public Random A03;
    public boolean A04;
    public boolean A05;

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        C24750yX.A0G(intent, 0);
        super.onNewIntent(intent);
        ArrayList arrayListA0t = this.A02;
        if (arrayListA0t == null) {
            arrayListA0t = AnonymousClass001.A0t();
            this.A02 = arrayListA0t;
        }
        arrayListA0t.add(intent);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 773972459 && i2 == 1062849428) {
            onBackPressed();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        long jNextLong;
        long jNextLong2;
        Intent intent;
        int iA00 = C0DX.A00(-1005546775);
        super.onCreate(null);
        C24750yX.A09(this);
        C24750yX.A0C(getIntent());
        if (!isTaskRoot() && (intent = getIntent()) != null && intent.hasCategory("android.intent.category.LAUNCHER") && AnonymousClass001.A1W("android.intent.action.MAIN", intent)) {
            finish();
        }
        Random random = this.A03;
        if (random == null) {
            random = new Random();
            this.A03 = random;
        }
        do {
            jNextLong = random.nextLong();
        } while (jNextLong == 0);
        this.A00 = jNextLong;
        C07A c07aA01 = C07A.A0Y.A01();
        c07aA01.A0V.add(this);
        setVisible(false);
        Random random2 = this.A03;
        if (random2 == null) {
            random2 = new Random();
            this.A03 = random2;
        }
        do {
            jNextLong2 = random2.nextLong();
        } while (jNextLong2 == 0);
        ComponentName component = getIntent().getComponent();
        if (component != null) {
            component.getClassName();
        }
        C24750yX.A0K(getApplication(), "null cannot be cast to non-null type com.facebook.base.app.HasCustomSplashScreenClass");
        Intent intent2 = new Intent(this, (Class<?>) MessengerSplashScreenActivity.class);
        intent2.setAction("com.facebook.showSplashScreen");
        intent2.setFlags(Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED);
        intent2.putExtra("com.facebook.base.app.originalIntent", getIntent());
        intent2.putExtra("com.facebook.base.app.rhaId", this.A00);
        intent2.putExtra("com.facebook.base.app.splashId", jNextLong2);
        c07aA01.A0T.add(Long.valueOf(jNextLong2));
        startActivityForResult(intent2, 773972459);
        this.A05 = true;
        C0DX.A07(413550012, iA00);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        int iA00 = C0DX.A00(367146704);
        C24750yX.A09(this);
        this.A04 = true;
        C07A.A0Y.A01().A0V.remove(this);
        super.onDestroy();
        C0DX.A07(278752514, iA00);
    }

    @Override // android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(-239484482);
        C24750yX.A09(this);
        super.onPause();
        C0DX.A07(-157782030, iA00);
    }

    @Override // android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(511167703);
        super.onResume();
        C24750yX.A09(this);
        C0DX.A07(-1983298760, iA00);
    }

    @Override // android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(738071358);
        super.onStart();
        C24750yX.A09(this);
        this.A05 = false;
        C0DX.A07(1172710205, iA00);
    }

    @Override // android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(-451427131);
        C24750yX.A09(this);
        this.A05 = true;
        super.onStop();
        C0DX.A07(1315835858, iA00);
    }
}
