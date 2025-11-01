package p000X;

import android.content.Context;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.moderatorcontrols.ModeratorControlsImplementation;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import redex.C$StoreFenceHelper;

/* renamed from: X.8JY */
/* loaded from: classes5.dex */
public final class C8JY implements InterfaceC22023AeL {
    public final Set A01 = new CopyOnWriteArraySet();
    public final C273418w A00 = C273318u.A00(66399);

    public static HashSet A00(int i) {
        return new HashSet(Math.max(0, i * 2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:607:0x039a, code lost:
    
        p000X.AbstractC30253EFc.A0F();
     */
    /* JADX WARN: Code restructure failed: missing block: B:609:0x03a1, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:620:0x03c1, code lost:
    
        r10.A0p();
        r2 = new p000X.C21313AGt();
        r2.is_moderator = r11;
        r2.action_capabilities_as_moderator = r1;
        r2.action_capabilities_as_participant = r9;
        r2.conference_capabilities_as_moderator = r12;
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r17.put(r16, r2);
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:698:0x052c, code lost:
    
        p000X.AbstractC30253EFc.A0E();
     */
    /* JADX WARN: Failed to calculate best type for var: r28v0 ??
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: java.lang.NullPointerException
     */
    /* JADX WARN: Not initialized variable reg: 28, insn: 0x053b: MOVE (r0 I:??[OBJECT, ARRAY]) = (r28 I:??[OBJECT, ARRAY]), block:B:702:0x053b */
    @Override // p000X.InterfaceC22023AeL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bld(String str, byte[] bArr) {
        C8JY c8jy;
        C9Z8 c9z8;
        int i;
        Set set;
        HashSet hashSetA00 = null;
        HashSet hashSetA002 = null;
        HashMap map = null;
        HashSet hashSetA003 = null;
        Boolean boolValueOf = null;
        String strA0l = null;
        Boolean boolValueOf2 = null;
        HashMap map2 = null;
        Boolean boolValueOf3 = null;
        try {
            C273418w.A0G(this.A00);
            AbstractC30253EFc abstractC30253EFcA00 = AbstractC33482FqL.A00(new C58952lF(), bArr);
            abstractC30253EFcA00.A0o();
            boolean z = false;
            boolean z2 = false;
            while (true) {
                C58942lE c58942lEA0h = abstractC30253EFcA00.A0h();
                byte b = c58942lEA0h.A00;
                if (b == 0) {
                    abstractC30253EFcA00.A0p();
                    Iterator it = this.A01.iterator();
                    while (it.hasNext()) {
                        C8MN c8mn = ((C8MP) it.next()).A00;
                        if (z2) {
                            if (boolValueOf3 != null) {
                                c8mn.A01.A02 = boolValueOf3;
                            }
                            if (map2 != null) {
                                C200919g4 c200919g4 = (C200919g4) C273418w.A0D(c8mn.A06);
                                if (!map2.equals(c200919g4.A00)) {
                                    c200919g4.A00 = ImmutableMap.copyOf((Map) map2);
                                }
                            }
                        }
                        if (z) {
                            if (hashSetA002 != null) {
                                c8mn.A01.A08 = hashSetA002;
                            }
                            if (hashSetA00 != null) {
                                c8mn.A01.A06 = hashSetA00;
                            }
                            if (hashSetA003 != null) {
                                c8mn.A01.A07 = hashSetA003;
                            }
                            if (map != null) {
                                Iterator itA10 = AnonymousClass001.A10(map);
                                while (itA10.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                    EnumC198569Zn enumC198569Zn = (EnumC198569Zn) entryA13.getKey();
                                    AGv aGv = (AGv) entryA13.getValue();
                                    if (enumC198569Zn.ordinal() == 1) {
                                        c8mn.A00 = ((InterfaceC22124Ag8) ((C8oM) C273418w.A0D(c8mn.A0A)).A01.getValue()).DCe().BKY();
                                        C8MN.A02(c8mn, "remote_mute_request_received");
                                        C0M4 c0m4 = c8mn.A08.A00;
                                        if (AbstractC165627oS.A0u(c0m4).A0Q) {
                                            C8JM c8jm = (C8JM) C273418w.A0D(c8mn.A0F);
                                            String str2 = aGv.action_issued_by;
                                            C24750yX.A0B(str2);
                                            C8JM.A08(c8jm, "mute_message_received", str2);
                                        }
                                        if (c8mn.A06() && (set = c8mn.A01.A08) != null && set.contains(EnumC198569Zn.SOFT_MUTE) && !AbstractC165627oS.A0u(c0m4).A0R) {
                                            C273418w.A0E(c8mn.A0E).execute(new AQD(c8mn));
                                            for (C1919492q c1919492q : c8mn.A0H) {
                                                String str3 = aGv.action_issued_by;
                                                ModeratorControlsImplementation moderatorControlsImplementation = c1919492q.A01;
                                                C273418w.A0E(moderatorControlsImplementation.A08).execute(new ASK(moderatorControlsImplementation, str3));
                                            }
                                        }
                                        HashSet hashSetA0x = AnonymousClass001.A0x();
                                        Set set2 = c8mn.A01.A04;
                                        if (set2 != null) {
                                            hashSetA0x.addAll(set2);
                                        }
                                        hashSetA0x.add(aGv.action_uuid);
                                        c8mn.A01.A04 = hashSetA0x;
                                        C8MN.A01(c8mn);
                                        C8MN.A02(c8mn, "remote_mute_request_executed");
                                    } else {
                                        C78343kV.A03.A06("ModeratorControlsStateSyncTopicManager", "Cannot support this new ModeratorActionType", enumC198569Zn);
                                    }
                                }
                            }
                        }
                        if (z2 && boolValueOf2 != null) {
                            c8mn.A01.A01 = boolValueOf2;
                        }
                        if (z) {
                            if (strA0l != null) {
                                c8mn.A01.A03 = strA0l;
                            }
                            if (boolValueOf != null) {
                                boolean z3 = (AbstractC165637oT.A0m(c8mn.A08).A0Q && c8mn.A03) ? c8mn.A01.A09 : true;
                                if (c8mn.A03 && !C24750yX.areEqual(Boolean.valueOf(z3), boolValueOf)) {
                                    for (C1919492q c1919492q2 : c8mn.A0H) {
                                        if (boolValueOf.booleanValue()) {
                                            c9z8 = C9Z8.A0f;
                                            i = 2132026953;
                                        } else {
                                            c9z8 = C9Z8.A0e;
                                            i = 2132026952;
                                        }
                                        ModeratorControlsImplementation moderatorControlsImplementation2 = c1919492q2.A01;
                                        String str4 = ((C8MN) C273418w.A0D(moderatorControlsImplementation2.A05)).A01.A03;
                                        if (str4 == null) {
                                            C78343kV.A03.A06("ModeratorControlsImplementation", "Moderator user id is null", new Object[0]);
                                        } else {
                                            UserKey userKeyA0a = C18N.A0a(str4);
                                            C2BR c2brA0L = AbstractC165617oR.A0L(moderatorControlsImplementation2.A06);
                                            Context context = moderatorControlsImplementation2.A00;
                                            C24750yX.A0F(userKeyA0a);
                                            c2brA0L.A00(context, c1919492q2.A00, userKeyA0a).A02(new AC0(c9z8, moderatorControlsImplementation2, i));
                                        }
                                    }
                                }
                                C273418w.A0E(c8mn.A0E).execute(new RunnableC21616ATo(c8mn, boolValueOf, str));
                                c8mn.A01.A09 = boolValueOf.booleanValue();
                            }
                        }
                        c8mn.A03 = true;
                    }
                    return;
                }
                short s = c58942lEA0h.A03;
                if (s != 1) {
                    if (s == 2 && b == 12) {
                        abstractC30253EFcA00.A0o();
                        boolValueOf2 = null;
                        boolValueOf3 = null;
                        map2 = null;
                        while (true) {
                            C58942lE c58942lEA0h2 = abstractC30253EFcA00.A0h();
                            byte b2 = c58942lEA0h2.A00;
                            if (b2 == 0) {
                                abstractC30253EFcA00.A0p();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                z2 = true;
                            } else {
                                int i2 = 0;
                                switch (c58942lEA0h2.A03) {
                                    case 1:
                                        if (b2 == 15) {
                                            int i3 = abstractC30253EFcA00.A0i().A01;
                                            ArrayList arrayListA0u = AnonymousClass001.A0u(Math.max(0, i3));
                                            if (i3 < 0) {
                                                AbstractC30253EFc.A0D();
                                                break;
                                            } else {
                                                while (i2 < i3) {
                                                    arrayListA0u.add(abstractC30253EFcA00.A0l());
                                                    i2++;
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFcA00, b2);
                                        }
                                    case 2:
                                        if (b2 == 2) {
                                            boolValueOf2 = Boolean.valueOf(abstractC30253EFcA00.A16());
                                        } else {
                                            TIF.A00(abstractC30253EFcA00, b2);
                                        }
                                    case 3:
                                        if (b2 == 11) {
                                            abstractC30253EFcA00.A0l();
                                        } else {
                                            TIF.A00(abstractC30253EFcA00, b2);
                                        }
                                    case 4:
                                        if (b2 == 2) {
                                            boolValueOf3 = Boolean.valueOf(abstractC30253EFcA00.A16());
                                        } else {
                                            TIF.A00(abstractC30253EFcA00, b2);
                                        }
                                    case 5:
                                        if (b2 == 13) {
                                            int i4 = abstractC30253EFcA00.A0j().A02;
                                            map2 = new HashMap(Math.max(0, i4 * 2));
                                            if (i4 < 0) {
                                                break;
                                            } else {
                                                while (i2 < i4) {
                                                    String strA0l2 = abstractC30253EFcA00.A0l();
                                                    abstractC30253EFcA00.A0o();
                                                    Boolean boolValueOf4 = null;
                                                    HashSet hashSetA004 = null;
                                                    HashSet hashSetA005 = null;
                                                    HashSet hashSetA006 = null;
                                                    while (true) {
                                                        C58942lE c58942lEA0h3 = abstractC30253EFcA00.A0h();
                                                        byte b3 = c58942lEA0h3.A00;
                                                        if (b3 == 0) {
                                                            break;
                                                        }
                                                        short s2 = c58942lEA0h3.A03;
                                                        if (s2 != 1) {
                                                            int i5 = 0;
                                                            if (s2 != 2) {
                                                                if (s2 != 3) {
                                                                    if (s2 == 4 && b3 == 14) {
                                                                        int i6 = abstractC30253EFcA00.A0k().A01;
                                                                        hashSetA006 = A00(i6);
                                                                        if (i6 < 0) {
                                                                            break;
                                                                        } else {
                                                                            while (i5 < i6) {
                                                                                int iA0f = abstractC30253EFcA00.A0f();
                                                                                hashSetA006.add(iA0f != 0 ? iA0f != 1 ? null : EnumC198519Zi.SOFT_MUTE_ALL : EnumC198519Zi.UNKNOWN);
                                                                                i5++;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFcA00, b3);
                                                                    }
                                                                } else if (b3 == 14) {
                                                                    int i7 = abstractC30253EFcA00.A0k().A01;
                                                                    hashSetA005 = A00(i7);
                                                                    if (i7 < 0) {
                                                                        break;
                                                                    } else {
                                                                        while (i5 < i7) {
                                                                            hashSetA005.add(EnumC198569Zn.A00(abstractC30253EFcA00.A0f()));
                                                                            i5++;
                                                                        }
                                                                    }
                                                                } else {
                                                                    TIF.A00(abstractC30253EFcA00, b3);
                                                                }
                                                            } else if (b3 == 14) {
                                                                int i8 = abstractC30253EFcA00.A0k().A01;
                                                                hashSetA004 = A00(i8);
                                                                if (i8 < 0) {
                                                                    break;
                                                                } else {
                                                                    while (i5 < i8) {
                                                                        hashSetA004.add(EnumC198569Zn.A00(abstractC30253EFcA00.A0f()));
                                                                        i5++;
                                                                    }
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFcA00, b3);
                                                            }
                                                        } else if (b3 == 2) {
                                                            boolValueOf4 = Boolean.valueOf(abstractC30253EFcA00.A16());
                                                        } else {
                                                            TIF.A00(abstractC30253EFcA00, b3);
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFcA00, b2);
                                        }
                                        break;
                                    case 6:
                                        if (b2 == 13) {
                                            int i9 = abstractC30253EFcA00.A0j().A02;
                                            HashMap map3 = new HashMap(Math.max(0, i9 * 2));
                                            if (i9 < 0) {
                                                break;
                                            } else {
                                                while (i2 < i9) {
                                                    map3.put(EnumC198569Zn.A00(abstractC30253EFcA00.A0f()), C59227TkV.A00(abstractC30253EFcA00));
                                                    i2++;
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFcA00, b2);
                                        }
                                    case 7:
                                        if (b2 == 13) {
                                            int i10 = abstractC30253EFcA00.A0j().A02;
                                            HashMap map4 = new HashMap(Math.max(0, i10 * 2));
                                            if (i10 < 0) {
                                                break;
                                            } else {
                                                while (i2 < i10) {
                                                    int iA0f2 = abstractC30253EFcA00.A0f();
                                                    map4.put(iA0f2 != 0 ? iA0f2 != 1 ? null : EnumC198519Zi.SOFT_MUTE_ALL : EnumC198519Zi.UNKNOWN, C59227TkV.A00(abstractC30253EFcA00));
                                                    i2++;
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFcA00, b2);
                                        }
                                    default:
                                        TIF.A00(abstractC30253EFcA00, b2);
                                }
                            }
                        }
                    } else {
                        TIF.A00(abstractC30253EFcA00, b);
                    }
                } else if (b == 12) {
                    abstractC30253EFcA00.A0o();
                    hashSetA003 = null;
                    boolValueOf = null;
                    strA0l = null;
                    hashSetA00 = null;
                    hashSetA002 = null;
                    map = null;
                    while (true) {
                        C58942lE c58942lEA0h4 = abstractC30253EFcA00.A0h();
                        byte b4 = c58942lEA0h4.A00;
                        if (b4 == 0) {
                            abstractC30253EFcA00.A0p();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            z = true;
                        } else {
                            int i11 = 0;
                            switch (c58942lEA0h4.A03) {
                                case 1:
                                    if (b4 == 2) {
                                        abstractC30253EFcA00.A16();
                                    } else {
                                        TIF.A00(abstractC30253EFcA00, b4);
                                    }
                                case 2:
                                    if (b4 == 2) {
                                        boolValueOf = Boolean.valueOf(abstractC30253EFcA00.A16());
                                    } else {
                                        TIF.A00(abstractC30253EFcA00, b4);
                                    }
                                case 3:
                                    if (b4 == 11) {
                                        strA0l = abstractC30253EFcA00.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFcA00, b4);
                                    }
                                case 4:
                                    if (b4 == 14) {
                                        int i12 = abstractC30253EFcA00.A0k().A01;
                                        hashSetA00 = A00(i12);
                                        if (i12 < 0) {
                                            break;
                                        } else {
                                            while (i11 < i12) {
                                                hashSetA00.add(EnumC198569Zn.A00(abstractC30253EFcA00.A0f()));
                                                i11++;
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFcA00, b4);
                                    }
                                case 5:
                                    if (b4 == 14) {
                                        int i13 = abstractC30253EFcA00.A0k().A01;
                                        hashSetA002 = A00(i13);
                                        if (i13 < 0) {
                                            break;
                                        } else {
                                            while (i11 < i13) {
                                                hashSetA002.add(EnumC198569Zn.A00(abstractC30253EFcA00.A0f()));
                                                i11++;
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFcA00, b4);
                                    }
                                case 6:
                                    if (b4 == 13) {
                                        int i14 = abstractC30253EFcA00.A0j().A02;
                                        map = new HashMap(Math.max(0, i14 * 2));
                                        if (i14 < 0) {
                                            break;
                                        } else {
                                            while (i11 < i14) {
                                                EnumC198569Zn enumC198569ZnA00 = EnumC198569Zn.A00(abstractC30253EFcA00.A0f());
                                                abstractC30253EFcA00.A0o();
                                                Long lValueOf = null;
                                                String strA0l3 = null;
                                                EnumC198569Zn enumC198569ZnA002 = null;
                                                String strA0l4 = null;
                                                String strA0l5 = null;
                                                while (true) {
                                                    C58942lE c58942lEA0h5 = abstractC30253EFcA00.A0h();
                                                    byte b5 = c58942lEA0h5.A00;
                                                    if (b5 == 0) {
                                                        abstractC30253EFcA00.A0p();
                                                        AGv aGv2 = new AGv();
                                                        aGv2.action_uuid = strA0l3;
                                                        aGv2.action_type = enumC198569ZnA002;
                                                        aGv2.action_issued_by = strA0l4;
                                                        aGv2.action_context = strA0l5;
                                                        aGv2.action_issued_time = lValueOf;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        map.put(enumC198569ZnA00, aGv2);
                                                        i11++;
                                                    } else {
                                                        short s3 = c58942lEA0h5.A03;
                                                        if (s3 != 1) {
                                                            if (s3 != 2) {
                                                                if (s3 != 3) {
                                                                    if (s3 != 4) {
                                                                        if (s3 == 5 && b5 == 10) {
                                                                            lValueOf = Long.valueOf(abstractC30253EFcA00.A0g());
                                                                        } else {
                                                                            TIF.A00(abstractC30253EFcA00, b5);
                                                                        }
                                                                    } else if (b5 == 11) {
                                                                        strA0l5 = abstractC30253EFcA00.A0l();
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFcA00, b5);
                                                                    }
                                                                } else if (b5 == 11) {
                                                                    strA0l4 = abstractC30253EFcA00.A0l();
                                                                } else {
                                                                    TIF.A00(abstractC30253EFcA00, b5);
                                                                }
                                                            } else if (b5 == 8) {
                                                                enumC198569ZnA002 = EnumC198569Zn.A00(abstractC30253EFcA00.A0f());
                                                            } else {
                                                                TIF.A00(abstractC30253EFcA00, b5);
                                                            }
                                                        } else if (b5 == 11) {
                                                            strA0l3 = abstractC30253EFcA00.A0l();
                                                        } else {
                                                            TIF.A00(abstractC30253EFcA00, b5);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFcA00, b4);
                                    }
                                    break;
                                case 7:
                                    if (b4 == 14) {
                                        int i15 = abstractC30253EFcA00.A0k().A01;
                                        hashSetA003 = A00(i15);
                                        if (i15 < 0) {
                                            break;
                                        } else {
                                            while (i11 < i15) {
                                                int iA0f3 = abstractC30253EFcA00.A0f();
                                                hashSetA003.add(iA0f3 != 0 ? iA0f3 != 1 ? null : EnumC198519Zi.SOFT_MUTE_ALL : EnumC198519Zi.UNKNOWN);
                                                i11++;
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFcA00, b4);
                                    }
                                default:
                                    TIF.A00(abstractC30253EFcA00, b4);
                            }
                        }
                    }
                } else {
                    TIF.A00(abstractC30253EFcA00, b);
                }
            }
        } catch (C79233mE e) {
            Iterator it2 = c8jy.A01.iterator();
            while (it2.hasNext()) {
                it2.next();
                C78343kV.A03.A02("ModeratorControlsStateSyncTopicManager", "Unable to deserialize moderator controls", e, new Object[0]);
            }
        }
    }
}
