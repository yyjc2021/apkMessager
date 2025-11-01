package com.facebook.messaging.msys.thread.camera.plugins.composerconfig.configuration;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableSet;
import p000X.C113775Vj;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes4.dex */
public final class CameraComposerConfiguration {
    public final Context A00;
    public final Fragment A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final ThreadKey A05;
    public final C113775Vj A06;
    public final C113775Vj A07;
    public final ImmutableSet A08;

    public CameraComposerConfiguration(Context context, Fragment fragment, FbUserSession fbUserSession, ThreadKey threadKey, C113775Vj c113775Vj, C113775Vj c113775Vj2, ImmutableSet immutableSet) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fragment, 2);
        C24750yX.A0G(threadKey, 3);
        C24750yX.A0G(immutableSet, 4);
        C24750yX.A0G(c113775Vj, 5);
        C24750yX.A0G(c113775Vj2, 6);
        C24750yX.A0G(fbUserSession, 7);
        this.A00 = context;
        this.A01 = fragment;
        this.A05 = threadKey;
        this.A08 = immutableSet;
        this.A06 = c113775Vj;
        this.A07 = c113775Vj2;
        this.A02 = fbUserSession;
        this.A03 = C273318u.A00(82808);
        this.A04 = C273318u.A00(81946);
    }
}
