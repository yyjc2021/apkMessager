package com.facebook.content;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Binder;
import com.facebook.messaging.provider.FamilyAppsUserValuesProvider;
import com.facebook.secure.content.base.AbstractContentProviderDelegate;
import java.util.Collections;
import java.util.Set;
import p000X.AbstractC061304u;
import p000X.AbstractC061404v;
import p000X.AbstractC28621Fn;
import p000X.AnonymousClass001;
import p000X.C061204t;
import p000X.C061604x;
import p000X.C061704y;
import p000X.C0DI;
import p000X.C0DR;
import p000X.C0FX;
import p000X.C0LV;
import p000X.C0M4;
import p000X.C0Z3;
import p000X.C18N;
import p000X.C273518x;
import p000X.C3G3;

/* loaded from: classes2.dex */
public abstract class FirstPartySecureContentProviderDelegate extends AbstractContentProviderDelegate {
    public Set A00;
    public final C0M4 A01;

    public FirstPartySecureContentProviderDelegate(C0Z3 c0z3) {
        super(c0z3);
        this.A01 = C273518x.A00(131090);
    }

    @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
    public final boolean A0e() throws C0FX {
        boolean zA04;
        boolean zA042;
        C061704y c061704yA00;
        Context context = ((C0LV) this).A00.getContext();
        try {
            zA04 = C0DR.A04(context, context.getApplicationInfo().uid, Binder.getCallingUid());
        } catch (SecurityException unused) {
            zA04 = false;
        }
        if (zA04) {
            return true;
        }
        C0M4 c0m4 = this.A01;
        boolean zA1X = C18N.A1X(C18N.A0N(c0m4), 2324152768329897269L);
        if (!C18N.A1X(C18N.A0N(c0m4), 2324152768329962806L)) {
            Set set = AbstractC28621Fn.A00;
            Set set2 = C3G3.A01;
            int callingUid = Binder.getCallingUid();
            PackageManager packageManager = context.getPackageManager();
            String[] packagesForUid = packageManager.getPackagesForUid(callingUid);
            int length = packagesForUid.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    zA042 = false;
                    break;
                }
                String str = packagesForUid[i];
                if (set.contains(str)) {
                    try {
                        Signature[] signatureArr = packageManager.getPackageInfo(str, 64).signatures;
                        if (signatureArr != null && signatureArr.length == 1 && set2.contains(C0DI.A03(signatureArr[0].toByteArray()))) {
                            zA042 = true;
                            break;
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                        continue;
                    }
                }
                i++;
            }
        } else {
            synchronized (this) {
                Set setUnmodifiableSet = this.A00;
                if (setUnmodifiableSet == null) {
                    setUnmodifiableSet = Collections.unmodifiableSet(AnonymousClass001.A0y(new C061204t[]{AbstractC061304u.A0j, AbstractC061304u.A1H, AbstractC061304u.A1e, AbstractC061304u.A26}));
                    this.A00 = setUnmodifiableSet;
                }
                C061604x c061604x = new C061604x();
                c061604x.A01 = AbstractC061404v.A02(setUnmodifiableSet);
                c061704yA00 = c061604x.A00();
            }
            zA042 = c061704yA00.A04(context, null, null);
        }
        if (zA1X) {
            if (zA042) {
                return true;
            }
            FamilyAppsUserValuesProvider.Impl impl = (FamilyAppsUserValuesProvider.Impl) this;
            if (impl.A03.A04(((C0LV) impl).A00.getContext(), null, null)) {
                return true;
            }
        }
        return false;
    }
}
