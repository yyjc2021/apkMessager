package p000X;

import android.hardware.Camera;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* renamed from: X.90V, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C90V implements Callable {

    /* renamed from: $t */
    public final int f614$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C90V(Object obj, Object obj2, int i) {
        this.f614$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws IOException {
        switch (this.f614$t) {
            case 0:
                return ((C1OB) AbstractC29061Hl.A06((AnonymousClass473) this.A00, 16586)).A06((AbstractC91064Mx) this.A01);
            case 1:
                C175088Ff c175088Ff = (C175088Ff) this.A00;
                C8L2 c8l2 = (C8L2) this.A01;
                if (c175088Ff.A0J != null && c175088Ff.A05 == c8l2) {
                    return null;
                }
                C175088Ff.A01(c175088Ff);
                if (c175088Ff.A0M) {
                    throw AnonymousClass001.A0T("Release resources requested. Aborting open camera operation.");
                }
                c175088Ff.A0L = false;
                c175088Ff.A05 = c8l2;
                C8L2.A00(c8l2);
                int i = c8l2.mCameraId;
                C0R8 c0r8 = C0R8.$redex_init_class;
                Camera cameraOpen = Camera.open(i);
                if (AbstractC09080Ik.A03()) {
                    AbstractC09080Ik.A02(cameraOpen);
                }
                c175088Ff.A0J = cameraOpen;
                if (c175088Ff.A0J != null) {
                    Camera camera = c175088Ff.A0J;
                    C54057QnH c54057QnH = new C54057QnH();
                    c54057QnH.A06 = camera;
                    c54057QnH.A00 = camera.getParameters();
                    c175088Ff.A07 = c54057QnH;
                    c175088Ff.A0J.setErrorCallback(c175088Ff.A0E);
                    return null;
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Camera.open returned null for id: ");
                C8L2 c8l22 = c175088Ff.A05;
                C8L2.A00(c8l22);
                sbA0k.append(c8l22.mCameraId);
                sbA0k.append(" facing: ");
                throw AnonymousClass001.A0T(AnonymousClass001.A0b(c175088Ff.A05, sbA0k));
            case 2:
                AOF aof = (AOF) this.A01;
                C5VN c5vn = aof.A03;
                FbUserSession fbUserSession = aof.A02;
                C5VS c5vs = (C5VS) this.A00;
                c5vn.A0C(fbUserSession, c5vs);
                if (c5vs.A00 == 0 || c5vs.A04 == 0) {
                    c5vs.A00 = 420;
                    c5vs.A04 = 420;
                }
                return AbstractC93734aB.A0p(c5vs);
            case 3:
                ImmutableCollection immutableCollection = (ImmutableCollection) ((Future) this.A00).get();
                ImmutableCollection immutableCollection2 = (ImmutableCollection) ((Future) this.A01).get();
                if (immutableCollection2 == null || immutableCollection2.isEmpty()) {
                    return immutableCollection;
                }
                if (immutableCollection == null || immutableCollection.isEmpty()) {
                    return immutableCollection2;
                }
                ImmutableList.Builder builderBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(immutableCollection.size() + immutableCollection2.size());
                LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                C4GG c4ggA0e = C18N.A0e(immutableCollection);
                while (c4ggA0e.hasNext()) {
                    User userA0Z = C18N.A0Z(c4ggA0e);
                    UserKey userKey = userA0Z.A0n;
                    if (!linkedHashSetA1B.contains(userKey)) {
                        C24750yX.A0F(userKey);
                        linkedHashSetA1B.add(userKey);
                        builderBuilderWithExpectedSize.add((Object) userA0Z);
                    }
                }
                C4GG c4ggA0e2 = C18N.A0e(immutableCollection2);
                while (c4ggA0e2.hasNext()) {
                    User userA0Z2 = C18N.A0Z(c4ggA0e2);
                    UserKey userKey2 = userA0Z2.A0n;
                    if (!linkedHashSetA1B.contains(userKey2)) {
                        C24750yX.A0F(userKey2);
                        linkedHashSetA1B.add(userKey2);
                        builderBuilderWithExpectedSize.add((Object) userA0Z2);
                    }
                }
                return builderBuilderWithExpectedSize.build();
            default:
                return ((C5RA) ((C9UN) this.A00).A00.get()).A01(new C44925LCs(), ((ImmutableList.Builder) this.A01).build());
        }
    }
}
