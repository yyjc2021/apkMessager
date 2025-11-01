package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.9wy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209199wy {
    public UserKey A00;
    public Boolean A01;
    public Boolean A02;
    public Boolean A03;
    public Long A04;
    public Long A05;
    public String A06;
    public String A07;
    public String A08;

    public C209199wy(UserKey userKey) {
        this.A00 = userKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void A00(ImmutableList immutableList) {
        String strA0k;
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            C194649Ge c194649Ge = (C194649Ge) c4ggA0e.next();
            if (c194649Ge != null) {
                String strA0t = c194649Ge.A0t(106079);
                C9EL c9elA0w = c194649Ge.A0w();
                if (strA0t != null && c9elA0w != null && (strA0k = c9elA0w.A0k()) != null) {
                    switch (strA0t.hashCode()) {
                        case -2129757656:
                            if (!strA0t.equals("peerUserID")) {
                                break;
                            } else {
                                this.A07 = strA0k;
                                break;
                            }
                        case -1992012396:
                            if (!strA0t.equals(TraceFieldType.Duration)) {
                                break;
                            } else {
                                this.A04 = C18O.A0c(strA0k);
                                break;
                            }
                        case -499559203:
                            if (!strA0t.equals("answered")) {
                                break;
                            } else {
                                this.A01 = Boolean.valueOf(Boolean.parseBoolean(strA0k));
                                break;
                            }
                        case 55126294:
                            if (!strA0t.equals("timestamp")) {
                                break;
                            } else {
                                this.A05 = C18O.A0c(strA0k);
                                break;
                            }
                        case 477482474:
                            if (!strA0t.equals("participantAppIds")) {
                                break;
                            } else {
                                this.A06 = strA0k;
                                break;
                            }
                        case 1247963664:
                            if (!strA0t.equals("senderID")) {
                                break;
                            } else {
                                this.A08 = strA0k;
                                if (this.A00 == null) {
                                    break;
                                } else {
                                    this.A02 = Boolean.valueOf(!strA0k.equals(r0.f3830id));
                                    break;
                                }
                            }
                        case 1332432249:
                            if (!strA0t.equals("videoCall")) {
                                break;
                            } else {
                                this.A03 = Boolean.valueOf(Boolean.parseBoolean(strA0k));
                                break;
                            }
                    }
                }
            }
        }
    }
}
