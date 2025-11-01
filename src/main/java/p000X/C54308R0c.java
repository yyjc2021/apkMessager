package p000X;

import androidx.media3.common.DrmInitData;
import java.util.ArrayList;
import java.util.UUID;

/* renamed from: X.R0c, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54308R0c implements InterfaceC55965RtN {
    public int A00;
    public C132756Mc A01;
    public C132756Mc A02;
    public C54310R0e A03;
    public InterfaceC55965RtN A04;
    public long A05;

    public void A00(InterfaceC55519Rjk interfaceC55519Rjk, long j) {
        InterfaceC55965RtN c54310R0e;
        if (interfaceC55519Rjk == null) {
            this.A04 = this.A03;
            return;
        }
        this.A05 = j;
        int i = this.A00;
        C54302Qzw c54302Qzw = (C54302Qzw) interfaceC55519Rjk;
        int i2 = 0;
        while (true) {
            int[] iArr = c54302Qzw.A00;
            if (i2 >= iArr.length) {
                AbstractC116545dq.A03("BaseMediaChunkOutput", AbstractC10760Rg.A0V("Unmatched track of type: ", i));
                c54310R0e = new C54310R0e();
                break;
            } else {
                if (i == iArr[i2]) {
                    c54310R0e = c54302Qzw.A01[i2];
                    break;
                }
                i2++;
            }
        }
        this.A04 = c54310R0e;
        C132756Mc c132756Mc = this.A02;
        if (c132756Mc != null) {
            c54310R0e.AVT(c132756Mc);
        }
    }

    @Override // p000X.InterfaceC55965RtN
    public /* synthetic */ void AQB(long j) {
    }

    @Override // p000X.InterfaceC55965RtN
    public void AVT(C132756Mc c132756Mc) {
        String str;
        int i;
        C132756Mc c132756McA0O = c132756Mc;
        C132756Mc c132756Mc2 = this.A01;
        if (c132756Mc2 != null) {
            C132756Mc c132756McA0O2 = c132756McA0O;
            if (c132756McA0O != c132756Mc2) {
                AbstractC116985ea.A00(c132756McA0O.A0b);
                String str2 = c132756Mc2.A0Y;
                String str3 = c132756Mc2.A0Z;
                String str4 = str3;
                if (str3 == null) {
                    str4 = c132756McA0O.A0Z;
                }
                String str5 = c132756McA0O.A0a;
                String str6 = str5;
                if (str5 == null) {
                    str6 = c132756Mc2.A0a;
                }
                int i2 = c132756McA0O.A04;
                int i3 = i2;
                if (i2 == -1) {
                    i3 = c132756Mc2.A04;
                }
                int i4 = c132756McA0O.A0I;
                if (i4 == -1) {
                    i4 = c132756Mc2.A0I;
                }
                String str7 = c132756McA0O.A0W;
                if (str7 == null) {
                    str7 = c132756Mc2.A0W;
                }
                C6OY c6oyA00 = c132756McA0O.A0U;
                if (c6oyA00 == null) {
                    c6oyA00 = c132756Mc2.A0U;
                } else {
                    C6OY c6oy = c132756Mc2.A0U;
                    if (c6oy != null) {
                        c6oyA00 = c6oyA00.A00(c6oy.A01);
                    }
                }
                float f = c132756McA0O.A01;
                if (f == -1.0f) {
                    f = c132756Mc2.A01;
                }
                int i5 = c132756McA0O.A0M | c132756Mc2.A0M;
                int i6 = c132756McA0O.A0J | c132756Mc2.A0J;
                DrmInitData drmInitData = c132756Mc2.A0T;
                DrmInitData drmInitData2 = c132756McA0O.A0T;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (drmInitData != null) {
                    str = drmInitData.A01;
                    for (DrmInitData.SchemeData schemeData : drmInitData.A02) {
                        if (schemeData.A03 != null) {
                            arrayListA0t.add(schemeData);
                        }
                    }
                } else {
                    str = null;
                }
                if (drmInitData2 != null) {
                    if (str == null) {
                        str = drmInitData2.A01;
                    }
                    int size = arrayListA0t.size();
                    for (DrmInitData.SchemeData schemeData2 : drmInitData2.A02) {
                        if (schemeData2.A03 != null) {
                            UUID uuid = schemeData2.A02;
                            while (true) {
                                if (i >= size) {
                                    arrayListA0t.add(schemeData2);
                                    break;
                                }
                                i = ((DrmInitData.SchemeData) arrayListA0t.get(i)).A02.equals(uuid) ? 0 : i + 1;
                            }
                        }
                    }
                }
                DrmInitData drmInitData3 = arrayListA0t.isEmpty() ? null : new DrmInitData(str, arrayListA0t);
                C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756McA0O);
                c133136NoA0N.A0W = str2;
                c133136NoA0N.A0X = str4;
                c133136NoA0N.A0Y = str6;
                c133136NoA0N.A0K = i5;
                c133136NoA0N.A0H = i6;
                c133136NoA0N.A03 = i3;
                c133136NoA0N.A0G = i4;
                c133136NoA0N.A0U = str7;
                c133136NoA0N.A0S = c6oyA00;
                c133136NoA0N.A00(drmInitData3);
                c133136NoA0N.A00 = f;
                c132756McA0O2 = AbstractC50863Ofy.A0O(c133136NoA0N);
            }
            C6PB c6pbA00 = C6PB.A00(c132756McA0O);
            C6PB c6pbA002 = C6PB.A00(c132756Mc2);
            C133136No c133136NoA0N2 = AbstractC50863Ofy.A0N(c132756McA0O2);
            C6PC c6pc = new C6PC(c6pbA00);
            c6pc.A01 = c6pbA002.A02;
            String str8 = c6pbA00.A05;
            if (str8 == null) {
                str8 = c6pbA002.A05;
            }
            c6pc.A04 = str8;
            String str9 = c6pbA00.A04;
            if (str9 == null) {
                str9 = c6pbA002.A04;
            }
            c6pc.A03 = str9;
            String str10 = c6pbA00.A08;
            if (str10 == null) {
                str10 = c6pbA002.A08;
            }
            c6pc.A07 = str10;
            String str11 = c6pbA00.A07;
            if (str11 == null) {
                str11 = c6pbA002.A07;
            }
            c6pc.A06 = str11;
            c133136NoA0N2.A0T = new C6PB(c6pc);
            c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0N2);
        }
        this.A02 = c132756McA0O;
        this.A04.AVT(c132756McA0O);
    }

    @Override // p000X.InterfaceC55965RtN
    public /* synthetic */ int CtI(InterfaceC55595RlI interfaceC55595RlI, int i, boolean z) {
        return this.A04.CtI(interfaceC55595RlI, i, z);
    }

    @Override // p000X.InterfaceC55965RtN
    public /* synthetic */ void CtJ(C6OJ c6oj, int i) {
        this.A04.CtJ(c6oj, i);
    }

    @Override // p000X.InterfaceC55965RtN
    public void CtK(C6OJ c6oj, int i, int i2) {
        this.A04.CtJ(c6oj, i);
    }

    @Override // p000X.InterfaceC55965RtN
    public int CtO(InterfaceC55595RlI interfaceC55595RlI, int i, int i2, boolean z) {
        return this.A04.CtI(interfaceC55595RlI, i, z);
    }

    @Override // p000X.InterfaceC55965RtN
    public void CtS(C133386Oo c133386Oo, int i, int i2, int i3, long j) {
        long j2 = this.A05;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.A04 = this.A03;
        }
        this.A04.CtS(c133386Oo, i, i2, i3, j);
    }
}
