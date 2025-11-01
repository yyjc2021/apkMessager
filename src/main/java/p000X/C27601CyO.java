package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.artifacto.AvatarArtifactRepository;
import java.util.Arrays;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.CyO */
/* loaded from: classes6.dex */
public final class C27601CyO {
    public final C273418w A01;
    public final C273418w A03;
    public final C273418w A02 = C273318u.A00(82541);
    public final ConcurrentHashMap A05 = new ConcurrentHashMap();
    public final Set A04 = Collections.synchronizedSet(AnonymousClass001.A0x());
    public Set A00 = Collections.synchronizedSet(AnonymousClass001.A0x());

    public C27601CyO(FbUserSession fbUserSession) {
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 82633);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 82542);
    }

    public final C22440Alf A00(String... strArr) {
        return C22440Alf.A00(this, C0Qt.A00(AbstractC07300Ae.A01(new C22390Akq(this, null, 5), AvatarArtifactRepository.A00(C22634Aow.A00, AbstractC22357AkI.A0H(this.A01), null, AbstractC061004r.A0D(strArr)), AbstractC07300Ae.A00), 100L), 3);
    }

    public final Object A01(String str, InterfaceC09350Kg interfaceC09350Kg, String[] strArr) throws Throwable {
        Object objA03 = AbstractC22357AkI.A0H(this.A01).A03(C22634Aow.A00, str, null, interfaceC09350Kg, (String[]) Arrays.copyOf(strArr, strArr.length));
        return objA03 != C0AY.A02 ? C0Es.A00 : objA03;
    }
}
