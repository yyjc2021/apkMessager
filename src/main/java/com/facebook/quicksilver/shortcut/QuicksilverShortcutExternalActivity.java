package com.facebook.quicksilver.shortcut;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.lang.reflect.InvocationTargetException;
import p000X.C0DX;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class QuicksilverShortcutExternalActivity extends Activity {
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        int iA00 = C0DX.A00(279661201);
        super.onCreate(bundle);
        Object objNewInstance = Class.forName("com.facebook.quicksilver.shortcut.QuicksilverShortcutExternalAction").getConstructor(Context.class).newInstance(this);
        C24750yX.A0K(objNewInstance, "null cannot be cast to non-null type com.facebook.quicksilver.shortcut.QuicksilverShortcutExternalActivity.IntentAction");
        Intent intent = getIntent();
        C24750yX.A0C(intent);
        ((QuicksilverShortcutExternalAction) objNewInstance).handle(intent);
        finish();
        C0DX.A07(211219378, iA00);
    }
}
