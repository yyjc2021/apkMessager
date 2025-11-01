package com.facebook.common.fragmentfactory;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import p000X.C18N;
import p000X.InterfaceC44217Ksz;

/* loaded from: classes8.dex */
public class DefaultFragmentFactory implements InterfaceC44217Ksz {
    public Class A00;

    @Override // p000X.InterfaceC44217Ksz
    public Fragment AKN(Intent intent) {
        try {
            Fragment fragment = (Fragment) this.A00.newInstance();
            fragment.setArguments(intent.getExtras());
            return fragment;
        } catch (IllegalAccessException e) {
            throw C18N.A0r("Default construction has access exception: ", e);
        } catch (InstantiationException e2) {
            throw C18N.A0r("Missing Default construction for Fragment: ", e2);
        }
    }
}
