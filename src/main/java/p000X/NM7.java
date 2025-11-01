package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.meta.trusteddevice.attestation.credentialstore.AttestedCredential;
import com.meta.trusteddevice.attestation.credentialstore.AttestedCredentialData;
import com.meta.trusteddevice.attestation.credentialstore.ExternalUser;
import com.meta.trusteddevice.attestation.credentialstore.Profile;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class NM7 {
    public final C5I4 A00 = C5IA.A00(OQG.A00, C5I4.A03);

    private final AttestedCredentialData A00(String str) {
        try {
            C5I4 c5i4 = this.A00;
            C47R[] c47rArr = AttestedCredentialData.$childSerializers;
            return (AttestedCredentialData) c5i4.A00(str, OJE.A00);
        } catch (Exception unused) {
            C47R[] c47rArr2 = AttestedCredentialData.$childSerializers;
            return new AttestedCredentialData(this instanceof C46537MEj ? ((FbUserSessionImpl) ((C46537MEj) this).A00).A02 : ((C46538MEk) this).A05, C18N.A10());
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r8v0 X.NM7) */
    public static final synchronized void A01(NM7 nm7, String str, String str2, String str3, Function1 function1) {
        AttestedCredentialData attestedCredentialData;
        synchronized (nm7) {
            boolean z = nm7 instanceof C46537MEj;
            String str4 = z ? ((FbUserSessionImpl) ((C46537MEj) nm7).A00).A02 : ((C46538MEk) nm7).A05;
            String strA04 = nm7.A04();
            if (strA04 == null || (attestedCredentialData = nm7.A00(strA04)) == null) {
                C47R[] c47rArr = AttestedCredentialData.$childSerializers;
                attestedCredentialData = new AttestedCredentialData(str4, C18N.A10());
            }
            Map map = attestedCredentialData.profiles;
            String strA03 = nm7.A03();
            Profile profile = (Profile) map.get(strA03);
            if (profile == null) {
                C47R[] c47rArr2 = Profile.$childSerializers;
                profile = new Profile(strA03, C18N.A10());
            }
            if (str == null || str2 == null) {
                profile.boundExternalUsers.clear();
            } else {
                String strA0b = AbstractC10760Rg.A0b(str, str2, '|');
                ExternalUser externalUser = (ExternalUser) profile.boundExternalUsers.get(strA0b);
                AttestedCredential attestedCredential = (AttestedCredential) function1.invoke(externalUser != null ? externalUser.attestedCredential : null);
                if (attestedCredential != null) {
                    if (str3 == null) {
                        ExternalUser externalUser2 = (ExternalUser) profile.boundExternalUsers.get(strA0b);
                        str3 = externalUser2 != null ? externalUser2.externalUserName : null;
                    }
                    profile.boundExternalUsers.put(strA0b, new ExternalUser(str, str2, str3, attestedCredential));
                } else {
                    profile.boundExternalUsers.remove(strA0b);
                }
            }
            Map map2 = attestedCredentialData.profiles;
            C5I4 c5i4 = nm7.A00;
            c5i4.A01(profile, OJG.A00);
            map2.put(strA03, profile);
            String strA01 = c5i4.A01(attestedCredentialData, OJE.A00);
            if (z) {
                C46537MEj c46537MEj = (C46537MEj) nm7;
                AbstractC99654l4.A02(c46537MEj.A00, c46537MEj.A02, strA01);
            } else {
                C46538MEk c46538MEk = (C46538MEk) nm7;
                C06F c06fAQD = c46538MEk.A01.AQD();
                c06fAQD.A0A(c46538MEk.A03, strA01);
                c06fAQD.A0D();
            }
        }
    }

    private String A03() {
        return this instanceof C46537MEj ? ((FbUserSessionImpl) ((C46537MEj) this).A00).A02 : ((C46538MEk) this).A04;
    }

    private String A04() {
        String string;
        if (this instanceof C46537MEj) {
            C46537MEj c46537MEj = (C46537MEj) this;
            string = AbstractC99654l4.A00(c46537MEj.A00, c46537MEj.A02, "");
        } else {
            C46538MEk c46538MEk = (C46538MEk) this;
            string = c46538MEk.A01.getString(c46538MEk.A03, "");
            C24750yX.A0F(string);
        }
        if (string.length() <= 0) {
            return null;
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0069 A[PHI: r2
      0x0069: PHI (r2v1 com.meta.trusteddevice.attestation.credentialstore.ExternalUser) = 
      (r2v4 com.meta.trusteddevice.attestation.credentialstore.ExternalUser)
      (r2v7 com.meta.trusteddevice.attestation.credentialstore.ExternalUser)
     binds: [B:21:0x0067, B:12:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MZ7 A02(String str, String str2, List list, boolean z) {
        Object next;
        C24750yX.A0H(str, 0, list);
        String strA04 = A04();
        if (strA04 == null) {
            MMG mmg = new MMG("NotFoundError", "Disk cache not found", false);
            LZ2 lz2 = new LZ2();
            lz2.A00 = mmg;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return lz2;
        }
        Profile profile = (Profile) A00(strA04).profiles.get(A03());
        Map map = profile != null ? profile.boundExternalUsers : null;
        if (str2 != null) {
            if (map != null) {
                ExternalUser externalUser = (ExternalUser) map.get(AbstractC10760Rg.A0b(str, str2, '|'));
                if (externalUser == null) {
                    Collection collectionValues = map.values();
                    if (collectionValues != null) {
                        Iterator it = collectionValues.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            if (list.contains(((ExternalUser) next).attestedCredential.credentialId)) {
                                break;
                            }
                        }
                        externalUser = (ExternalUser) next;
                        if (externalUser != null) {
                            if (z || list.contains(externalUser.attestedCredential.credentialId)) {
                                LZ1 lz1 = new LZ1();
                                lz1.A00 = externalUser;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return lz1;
                            }
                        }
                    }
                }
            }
        } else if (map != null) {
        }
        MMG mmg2 = new MMG("NotFoundError", "Allowed credential ids are empty or do not match", false);
        LZ2 lz22 = new LZ2();
        lz22.A00 = mmg2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lz22;
    }

    public final List A05() {
        Profile profile;
        Map map;
        Collection collectionValues;
        String strA04 = A04();
        if (strA04 == null || (profile = (Profile) A00(strA04).profiles.get(A03())) == null || (map = profile.boundExternalUsers) == null || (collectionValues = map.values()) == null) {
            return C17700kr.A00;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : collectionValues) {
            AbstractC44814L6t.A1Q(((ExternalUser) obj).attestedCredential.credentialType, "enrolled", obj, arrayListA0t);
        }
        return arrayListA0t;
    }

    public final List A06(String str) {
        Profile profile;
        Map map;
        Collection collectionValues;
        C24750yX.A0G(str, 0);
        String strA04 = A04();
        if (strA04 == null || (profile = (Profile) A00(strA04).profiles.get(A03())) == null || (map = profile.boundExternalUsers) == null || (collectionValues = map.values()) == null) {
            return C17700kr.A00;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : collectionValues) {
            AbstractC44814L6t.A1Q(((ExternalUser) obj).externalUserOrigin, str, obj, arrayListA0t);
        }
        return arrayListA0t;
    }
}
