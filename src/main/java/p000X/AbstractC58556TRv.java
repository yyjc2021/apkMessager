package p000X;

import android.text.TextUtils;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: X.TRv */
/* loaded from: classes11.dex */
public abstract class AbstractC58556TRv {
    /* JADX WARN: Multi-variable type inference failed */
    public static String A00(Object obj, int i) {
        StringBuilder sbA0k;
        String str;
        boolean zA1U;
        if (i > 10) {
            return "ERROR: Recursive toString calls";
        }
        if (obj == null) {
            return "";
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Integer) {
                zA1U = AnonymousClass001.A01(obj);
            } else if (obj instanceof Long) {
                zA1U = (AnonymousClass001.A07(obj) > 0L ? 1 : (AnonymousClass001.A07(obj) == 0L ? 0 : -1));
            } else if (obj instanceof Double) {
                zA1U = (AbstractC50863Ofy.A01(obj) > 0.0d ? 1 : (AbstractC50863Ofy.A01(obj) == 0.0d ? 0 : -1));
            } else {
                if (!(obj instanceof Boolean)) {
                    if (obj instanceof List) {
                        sbA0k = AnonymousClass001.A0k();
                        if (i > 0) {
                            sbA0k.append("[");
                        }
                        int length = sbA0k.length();
                        for (Object obj2 : (List) obj) {
                            if (sbA0k.length() > length) {
                                sbA0k.append(", ");
                            }
                            sbA0k.append(A00(obj2, i + 1));
                        }
                        if (i > 0) {
                            str = "]";
                            sbA0k.append(str);
                        }
                    } else if (obj instanceof Map) {
                        sbA0k = AnonymousClass001.A0k();
                        Iterator itA10 = AnonymousClass001.A10(new TreeMap((Map) obj));
                        boolean z = false;
                        int length2 = 0;
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            String strA00 = A00(entryA13.getValue(), i + 1);
                            if (!TextUtils.isEmpty(strA00)) {
                                if (i > 0 && !z) {
                                    sbA0k.append("{");
                                    length2 = sbA0k.length();
                                    z = true;
                                }
                                if (sbA0k.length() > length2) {
                                    sbA0k.append(", ");
                                }
                                sbA0k.append(AnonymousClass001.A0j(entryA13));
                                sbA0k.append('=');
                                sbA0k.append(strA00);
                            }
                        }
                        if (z) {
                            str = "}";
                            sbA0k.append(str);
                        }
                    }
                    return sbA0k.toString();
                }
                zA1U = AnonymousClass001.A1U(obj);
            }
            if (!zA1U) {
                return "";
            }
        } else if (TextUtils.isEmpty((String) obj)) {
            return "";
        }
        return obj.toString();
    }

    public static String A01(Object obj, Object obj2, AbstractMap abstractMap) {
        abstractMap.put(obj, obj2);
        return A00(abstractMap, 0);
    }

    public void A02(AbstractC58556TRv abstractC58556TRv) {
        Map map;
        Map map2;
        if (this instanceof SRT) {
            SRT srt = (SRT) this;
            SRT srt2 = (SRT) abstractC58556TRv;
            if (!TextUtils.isEmpty(srt.A01)) {
                srt2.A01 = srt.A01;
            }
            if (!TextUtils.isEmpty(srt.A02)) {
                srt2.A02 = srt.A02;
            }
            if (!TextUtils.isEmpty(srt.A03)) {
                srt2.A03 = srt.A03;
            }
            if (!TextUtils.isEmpty(srt.A04)) {
                srt2.A04 = srt.A04;
            }
            if (srt.A06) {
                srt2.A06 = true;
            }
            if (!TextUtils.isEmpty(srt.A05)) {
                srt2.A05 = srt.A05;
            }
            boolean z = srt.A07;
            if (z) {
                srt2.A07 = z;
            }
            double d = srt.A00;
            if (d != 0.0d) {
                C1ZW.A08(d >= 0.0d && d <= 100.0d, "Sample rate must be between 0% and 100%");
                srt2.A00 = d;
                return;
            }
            return;
        }
        if (this instanceof SRM) {
            SRM srm = (SRM) this;
            SRM srm2 = (SRM) abstractC58556TRv;
            if (!TextUtils.isEmpty(srm.A00)) {
                srm2.A00 = srm.A00;
            }
            boolean z2 = srm.A01;
            if (z2) {
                srm2.A01 = z2;
                return;
            }
            return;
        }
        if (this instanceof SRQ) {
            SRQ srq = (SRQ) this;
            SRQ srq2 = (SRQ) abstractC58556TRv;
            if (!TextUtils.isEmpty(srq.A01)) {
                srq2.A01 = srq.A01;
            }
            if (!TextUtils.isEmpty(srq.A03)) {
                srq2.A03 = srq.A03;
            }
            if (!TextUtils.isEmpty(srq.A02)) {
                srq2.A02 = srq.A02;
            }
            long j = srq.A00;
            if (j != 0) {
                srq2.A00 = j;
                return;
            }
            return;
        }
        if (this instanceof SRO) {
            SRO sro = (SRO) this;
            SRO sro2 = (SRO) abstractC58556TRv;
            sro2.A01.addAll(sro.A01);
            sro2.A00.addAll(sro.A00);
            Iterator itA12 = AnonymousClass001.A12(sro.A02);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                entryA13.getKey();
                Iterator it = ((List) entryA13.getValue()).iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
            return;
        }
        if (this instanceof SRR) {
            SRR srr = (SRR) this;
            SRR srr2 = (SRR) abstractC58556TRv;
            int i = srr.A00;
            if (i != 0) {
                srr2.A00 = i;
            }
            int i2 = srr.A01;
            if (i2 != 0) {
                srr2.A01 = i2;
            }
            int i3 = srr.A02;
            if (i3 != 0) {
                srr2.A02 = i3;
            }
            int i4 = srr.A03;
            if (i4 != 0) {
                srr2.A03 = i4;
            }
            int i5 = srr.A04;
            if (i5 != 0) {
                srr2.A04 = i5;
            }
            if (TextUtils.isEmpty(srr.A05)) {
                return;
            }
            srr2.A05 = srr.A05;
            return;
        }
        if (this instanceof SRL) {
            SRL srl = (SRL) abstractC58556TRv;
            C1ZW.A02(srl);
            map = srl.A00;
            map2 = ((SRL) this).A00;
        } else if (this instanceof SRK) {
            map = ((SRK) abstractC58556TRv).A00;
            map2 = ((SRK) this).A00;
        } else {
            if (!(this instanceof SRJ)) {
                if (this instanceof SRU) {
                    SRU sru = (SRU) this;
                    SRU sru2 = (SRU) abstractC58556TRv;
                    if (!TextUtils.isEmpty(sru.A00)) {
                        sru2.A00 = sru.A00;
                    }
                    if (!TextUtils.isEmpty(sru.A02)) {
                        sru2.A02 = sru.A02;
                    }
                    if (!TextUtils.isEmpty(sru.A03)) {
                        sru2.A03 = sru.A03;
                    }
                    if (!TextUtils.isEmpty(sru.A04)) {
                        sru2.A04 = sru.A04;
                    }
                    if (!TextUtils.isEmpty(sru.A05)) {
                        sru2.A05 = sru.A05;
                    }
                    if (!TextUtils.isEmpty(sru.A01)) {
                        sru2.A01 = sru.A01;
                    }
                    if (!TextUtils.isEmpty(sru.A06)) {
                        sru2.A06 = sru.A06;
                    }
                    if (!TextUtils.isEmpty(sru.A07)) {
                        sru2.A07 = sru.A07;
                    }
                    if (!TextUtils.isEmpty(sru.A08)) {
                        sru2.A08 = sru.A08;
                    }
                    if (TextUtils.isEmpty(sru.A09)) {
                        return;
                    }
                    sru2.A09 = sru.A09;
                    return;
                }
                if (this instanceof SRV) {
                    ((SRV) this).A03((SRV) abstractC58556TRv);
                    return;
                }
                if (this instanceof SRP) {
                    SRP srp = (SRP) this;
                    SRP srp2 = (SRP) abstractC58556TRv;
                    if (!TextUtils.isEmpty(srp.A02)) {
                        srp2.A02 = srp.A02;
                    }
                    long j2 = srp.A00;
                    if (j2 != 0) {
                        srp2.A00 = j2;
                    }
                    if (!TextUtils.isEmpty(srp.A01)) {
                        srp2.A01 = srp.A01;
                    }
                    if (TextUtils.isEmpty(srp.A03)) {
                        return;
                    }
                    srp2.A03 = srp.A03;
                    return;
                }
                if (this instanceof SRN) {
                    SRN srn = (SRN) this;
                    SRN srn2 = (SRN) abstractC58556TRv;
                    if (!TextUtils.isEmpty(srn.A00)) {
                        srn2.A00 = srn.A00;
                    }
                    if (!TextUtils.isEmpty(srn.A01)) {
                        srn2.A01 = srn.A01;
                    }
                    if (TextUtils.isEmpty(srn.A02)) {
                        return;
                    }
                    srn2.A02 = srn.A02;
                    return;
                }
                SRS srs = (SRS) this;
                SRS srs2 = (SRS) abstractC58556TRv;
                if (!TextUtils.isEmpty(srs.A02)) {
                    srs2.A02 = srs.A02;
                }
                int i6 = srs.A00;
                if (i6 != 0) {
                    srs2.A00 = i6;
                }
                int i7 = srs.A01;
                if (i7 != 0) {
                    srs2.A01 = i7;
                }
                if (!TextUtils.isEmpty(srs.A03)) {
                    srs2.A03 = srs.A03;
                }
                if (!TextUtils.isEmpty(srs.A04)) {
                    String str = srs.A04;
                    if (TextUtils.isEmpty(str)) {
                        str = null;
                    }
                    srs2.A04 = str;
                }
                boolean z3 = srs.A05;
                if (z3) {
                    srs2.A05 = z3;
                }
                boolean z4 = srs.A06;
                if (z4) {
                    srs2.A06 = z4;
                    return;
                }
                return;
            }
            map = ((SRJ) abstractC58556TRv).A00;
            map2 = ((SRJ) this).A00;
        }
        map.putAll(map2);
    }
}
