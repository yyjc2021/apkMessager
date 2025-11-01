package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.camera.plugins.composerconfig.configuration.CameraComposerConfiguration;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.6uu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147846uu {
    public CameraComposerConfiguration A00;
    public Object A01;
    public final Context A02;
    public final Fragment A03;
    public final FbUserSession A04;
    public final ThreadKey A06;
    public final C113775Vj A07;
    public final C113775Vj A08;
    public final ImmutableSet A0A;
    public final C4H2 A05 = C1Y9.A02;
    public final C1YE A09 = C1YE.A01;

    public C147846uu(Context context, Fragment fragment, FbUserSession fbUserSession, ThreadKey threadKey, C113775Vj c113775Vj, C113775Vj c113775Vj2, ImmutableSet immutableSet) {
        this.A04 = fbUserSession;
        this.A02 = context;
        this.A03 = fragment;
        this.A06 = threadKey;
        this.A0A = immutableSet;
        this.A07 = c113775Vj;
        this.A08 = c113775Vj2;
    }
}
