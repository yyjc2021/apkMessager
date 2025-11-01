package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.facebook.common.util.TriState;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.H6z */
/* loaded from: classes7.dex */
public final class C35909H6z implements InterfaceC44360KvO {
    public static final ImmutableList A06 = ImmutableList.m414of((Object) "com.facebook.browser.lite.BrowserLiteActivity", (Object) "com.facebook.browser.lite.BrowserLiteFallbackActivity", (Object) "com.facebook.browser.lite.BrowserLite2Activity", (Object) "com.facebook.browser.lite.BrowserLiteInMainProcessActivity");
    public Context A00;
    public C0NH A01;
    public C40691qE A02;
    public C47P A03;
    public String A04;
    public List A05;

    @Override // p000X.InterfaceC44360KvO
    public TriState BYZ(Intent intent) {
        String strValueOf = String.valueOf(intent.getData());
        Iterator it = this.A05.iterator();
        while (it.hasNext()) {
            if (AnonymousClass001.A0h(it).equals(strValueOf)) {
                return TriState.YES;
            }
        }
        ComponentName component = intent.getComponent();
        if (component != null) {
            if (A06.contains(component.getClassName())) {
                return TriState.NO;
            }
            if (this.A04.equals(component.getPackageName())) {
                this.A01.DBI("fix:shall_start_internal_activity_instead", String.valueOf(intent));
                return TriState.YES;
            }
        }
        return TriState.UNSET;
    }
}
