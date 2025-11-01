package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.OzO, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51726OzO extends AbstractC54242Qyu {
    public PcT A00;
    public InterfaceC165187nV A01;
    public String A02;
    public boolean A03;
    public Integer A04;

    @Override // p000X.AbstractC54242Qyu
    public boolean A03() {
        return (super.A01 != -1 || super.A03 == null) ? super.A03() : this.A04 == C0RG.A0C;
    }

    @Override // p000X.InterfaceC56106Rw6
    public void A7p(InterfaceC55897Rrz interfaceC55897Rrz) {
        this.A01 = (InterfaceC165187nV) AbstractC50867Og2.A0P(interfaceC55897Rrz);
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public long Cf9(C6OB c6ob) throws IOException {
        InterfaceC165187nV interfaceC165187nV;
        Map mapBAo;
        String strA0w;
        String strA00 = AbstractC93724aA.A00(1724);
        C24750yX.A0G(c6ob, 0);
        InterfaceC165187nV interfaceC165187nV2 = this.A01;
        if (interfaceC165187nV2 != null) {
            interfaceC165187nV2.CbJ(c6ob, EnumC139586g8.NOT_CACHED);
        }
        try {
            InterfaceC165157nS interfaceC165157nS = super.A02;
            if (interfaceC165157nS == null) {
                throw AnonymousClass001.A0H("No http data source.");
            }
            Long lValueOf = Long.valueOf(interfaceC165157nS.Cf9(c6ob));
            long jLongValue = lValueOf != null ? lValueOf.longValue() : 0L;
            int i = (int) jLongValue;
            super.A01 = i;
            super.A00 = 0;
            if (i == -1) {
                this.A00 = new PcT();
                this.A04 = C0RG.A00;
            } else if (i <= 1048576) {
                super.A03 = new byte[i];
            }
            if (this.A01 != null) {
                InterfaceC165157nS interfaceC165157nS2 = super.A02;
                if (interfaceC165157nS2 != null && (mapBAo = interfaceC165157nS2.BAo()) != null) {
                    String string = c6ob.A06.toString();
                    String str = this.A02;
                    AbstractMap.SimpleEntry[] simpleEntryArr = C116525do.A0A;
                    List listA0y = AbstractC44810L6p.A0y("x-fb-video-livetrace-parentsource", mapBAo);
                    int i2 = 0;
                    String str2 = null;
                    if (listA0y != null) {
                        strA0w = C18N.A0w(listA0y, 0);
                        C116525do.A07.put(string, strA0w);
                    } else {
                        strA0w = null;
                    }
                    List listA0y2 = AbstractC44810L6p.A0y("x-fb-video-livetrace-ids", mapBAo);
                    if (listA0y2 != null) {
                        String strA0w2 = C18N.A0w(listA0y2, 0);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        for (String str3 : strA0w2.split(",[\\s]*")) {
                            try {
                                String[] strArrSplit = str3.split(":");
                                long jA0C = C18N.A0C(strArrSplit, 0);
                                long jA0C2 = 1000 * C18N.A0C(strArrSplit, 1);
                                C52460Pnk c52460Pnk = new C52460Pnk();
                                c52460Pnk.A00 = jA0C2;
                                c52460Pnk.A01 = jA0C;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t.add(c52460Pnk);
                            } catch (NumberFormatException unused) {
                            }
                        }
                        C52460Pnk[] c52460PnkArr = (C52460Pnk[]) arrayListA0t.toArray(new C52460Pnk[arrayListA0t.size()]);
                        AbstractMap.SimpleEntry[] simpleEntryArr2 = C116525do.A0A;
                        while (true) {
                            AbstractMap.SimpleEntry simpleEntry = simpleEntryArr2[i2];
                            if (mapBAo.get(simpleEntry.getKey()) != null) {
                                str2 = (String) simpleEntry.getValue();
                                break;
                            }
                            i2++;
                            if (i2 >= 3) {
                                break;
                            }
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C116525do c116525do = new C116525do();
                        c116525do.A04 = string;
                        c116525do.A05 = str;
                        c116525do.A06 = c52460PnkArr;
                        c116525do.A02 = strA0w;
                        c116525do.A03 = "SUCCESS";
                        c116525do.A01 = str2;
                        c116525do.A00 = jCurrentTimeMillis;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        InterfaceC165187nV interfaceC165187nV3 = this.A01;
                        if (interfaceC165187nV3 != null) {
                            interfaceC165187nV3.CbH("live_trace", c116525do);
                        }
                    }
                    A02(this.A01);
                }
                if (c6ob.A07 != null) {
                    Map map = C6OD.A00(c6ob).A0P;
                    if (map.containsKey(strA00) && (interfaceC165187nV = this.A01) != null) {
                        String strA0c = AnonymousClass001.A0c(strA00, map);
                        if (strA0c == null) {
                            strA0c = "";
                        }
                        interfaceC165187nV.Cyb(strA0c);
                    }
                }
            }
            return jLongValue;
        } catch (IOException e) {
            InterfaceC165187nV interfaceC165187nV4 = this.A01;
            if (interfaceC165187nV4 != null) {
                interfaceC165187nV4.CbE(e);
            }
            throw e;
        }
    }

    @Override // p000X.InterfaceC165167nT
    public void cancel() {
        if (this.A03) {
            InterfaceC165157nS interfaceC165157nS = super.A02;
            if (interfaceC165157nS != null) {
                interfaceC165157nS.cancel();
            }
            InterfaceC165187nV interfaceC165187nV = this.A01;
            if (interfaceC165187nV != null) {
                interfaceC165187nV.CbC();
            }
        }
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public void close() throws IOException {
        PcT pcT = this.A00;
        if (pcT != null) {
            super.A03 = pcT.A00();
            this.A00 = null;
            AbstractC116205dI.A01(this.A04);
            Integer num = this.A04;
            if (num == C0RG.A00 || num == C0RG.A01) {
                this.A04 = C0RG.A0N;
            }
        }
        try {
            InterfaceC165157nS interfaceC165157nS = super.A02;
            if (interfaceC165157nS != null) {
                interfaceC165157nS.close();
            }
            super.A02 = null;
            this.A01 = null;
        } catch (IOException e) {
            InterfaceC165187nV interfaceC165187nV = this.A01;
            if (interfaceC165187nV != null) {
                interfaceC165187nV.CbE(e);
            }
            throw e;
        }
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) throws IOException {
        String strA00;
        C24750yX.A0G(bArr, 0);
        int i3 = super.A01;
        if (i3 != -1) {
            int i4 = i3 - super.A00;
            if (i4 == 0) {
                return -1;
            }
            if (i2 > i4) {
                i2 = i4;
            }
        }
        if (i2 > 0) {
            try {
                InterfaceC165157nS interfaceC165157nS = super.A02;
                if (interfaceC165157nS != null) {
                    i2 = interfaceC165157nS.read(bArr, i, i2);
                    if (i2 > 0) {
                        byte[] bArr2 = super.A03;
                        if (bArr2 != null) {
                            System.arraycopy(bArr, i, bArr2, super.A00, i2);
                        } else if (this.A00 != null) {
                            Integer num = this.A04;
                            Integer num2 = C0RG.A01;
                            if (num != num2) {
                                if (num != C0RG.A00) {
                                    String strA002 = C18M.A00(311);
                                    if (num != null) {
                                        switch (num.intValue()) {
                                            case 1:
                                                strA00 = "Partial";
                                                break;
                                            case 2:
                                                strA00 = C18M.A00(131);
                                                break;
                                            case 3:
                                                strA00 = "Canceled";
                                                break;
                                            default:
                                                strA00 = "Started";
                                                break;
                                        }
                                    } else {
                                        strA00 = StrictModeDI.empty;
                                    }
                                    AbstractC50863Ofy.A1R(strA002, strA00, "NonPrefetchDataSource");
                                }
                                this.A04 = num2;
                            }
                            PcT pcT = this.A00;
                            if (pcT != null) {
                                pcT.write(bArr, i, i2);
                            }
                        }
                        super.A00 += i2;
                        return i2;
                    }
                } else {
                    i2 = -1;
                }
                if (super.A01 == -1 && i2 == -1) {
                    this.A04 = C0RG.A0C;
                    return i2;
                }
            } catch (IOException e) {
                InterfaceC165187nV interfaceC165187nV = this.A01;
                if (interfaceC165187nV != null) {
                    interfaceC165187nV.CbE(e);
                }
                throw e;
            }
        }
        return i2;
    }
}
