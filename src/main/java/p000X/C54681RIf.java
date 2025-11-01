package p000X;

import androidx.media3.common.util.Util;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.google.common.collect.ImmutableList;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import redex.C$StoreFenceHelper;

/* renamed from: X.RIf */
/* loaded from: classes10.dex */
public final class C54681RIf implements InterfaceC55771Rp6 {
    public int A00;
    public ImmutableList A01;

    /* JADX WARN: Failed to find 'out' block for switch in B:94:0x005e. Please report as an issue. */
    public static C54681RIf A00(C6OJ c6oj, int i) {
        InterfaceC55771Rp6 interfaceC55771Rp6;
        StringBuilder sbA0k;
        String str;
        int iA09;
        String str2;
        C133136No c133136NoA0M;
        String str3;
        String str4;
        InterfaceC55771Rp6 interfaceC55771Rp6A00;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        int i2 = c6oj.A00;
        int iA00 = -2;
        while (c6oj.A05() > 8) {
            int iA07 = c6oj.A07();
            int iA072 = c6oj.A01 + c6oj.A07();
            c6oj.A0W(iA072);
            if (iA07 == 1414744396) {
                interfaceC55771Rp6A00 = A00(c6oj, c6oj.A07());
            } else {
                switch (iA07) {
                    case 1718776947:
                        if (iA00 == 2) {
                            c6oj.A0Y(4);
                            int iA073 = c6oj.A07();
                            int iA074 = c6oj.A07();
                            c6oj.A0Y(4);
                            iA09 = c6oj.A07();
                            switch (iA09) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str4 = "video/mp4v-es";
                                    c133136NoA0M = AbstractC50863Ofy.A0M();
                                    c133136NoA0M.A0O = iA073;
                                    c133136NoA0M.A0B = iA074;
                                    c133136NoA0M.A02(str4);
                                    C132756Mc c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M);
                                    C54677RIb c54677RIb = new C54677RIb();
                                    c54677RIb.A00 = c132756McA0O;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    interfaceC55771Rp6A00 = c54677RIb;
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str4 = "video/avc";
                                    c133136NoA0M = AbstractC50863Ofy.A0M();
                                    c133136NoA0M.A0O = iA073;
                                    c133136NoA0M.A0B = iA074;
                                    c133136NoA0M.A02(str4);
                                    C132756Mc c132756McA0O2 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                    C54677RIb c54677RIb2 = new C54677RIb();
                                    c54677RIb2.A00 = c132756McA0O2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    interfaceC55771Rp6A00 = c54677RIb2;
                                    break;
                                case 842289229:
                                    str4 = "video/mp42";
                                    c133136NoA0M = AbstractC50863Ofy.A0M();
                                    c133136NoA0M.A0O = iA073;
                                    c133136NoA0M.A0B = iA074;
                                    c133136NoA0M.A02(str4);
                                    C132756Mc c132756McA0O22 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                    C54677RIb c54677RIb22 = new C54677RIb();
                                    c54677RIb22.A00 = c132756McA0O22;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    interfaceC55771Rp6A00 = c54677RIb22;
                                    break;
                                case 859066445:
                                    str4 = "video/mp43";
                                    c133136NoA0M = AbstractC50863Ofy.A0M();
                                    c133136NoA0M.A0O = iA073;
                                    c133136NoA0M.A0B = iA074;
                                    c133136NoA0M.A02(str4);
                                    C132756Mc c132756McA0O222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                    C54677RIb c54677RIb222 = new C54677RIb();
                                    c54677RIb222.A00 = c132756McA0O222;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    interfaceC55771Rp6A00 = c54677RIb222;
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str4 = "video/mjpeg";
                                    c133136NoA0M = AbstractC50863Ofy.A0M();
                                    c133136NoA0M.A0O = iA073;
                                    c133136NoA0M.A0B = iA074;
                                    c133136NoA0M.A02(str4);
                                    C132756Mc c132756McA0O2222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                    C54677RIb c54677RIb2222 = new C54677RIb();
                                    c54677RIb2222.A00 = c132756McA0O2222;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    interfaceC55771Rp6A00 = c54677RIb2222;
                                    break;
                                default:
                                    sbA0k = AnonymousClass001.A0k();
                                    str3 = "Ignoring track with unsupported compression ";
                                    sbA0k.append(str3);
                                    sbA0k.append(iA09);
                                    AbstractC116545dq.A04("StreamFormatChunk", sbA0k.toString());
                                    break;
                            }
                        } else if (iA00 == 1) {
                            iA09 = c6oj.A09();
                            if (iA09 == 1) {
                                str2 = "audio/raw";
                            } else if (iA09 == 85) {
                                str2 = "audio/mpeg";
                            } else if (iA09 == 255) {
                                str2 = "audio/mp4a-latm";
                            } else if (iA09 == 8192) {
                                str2 = "audio/ac3";
                            } else if (iA09 != 8193) {
                                sbA0k = AnonymousClass001.A0k();
                                str3 = "Ignoring track with unsupported format tag ";
                                sbA0k.append(str3);
                                sbA0k.append(iA09);
                                AbstractC116545dq.A04("StreamFormatChunk", sbA0k.toString());
                            } else {
                                str2 = "audio/vnd.dts";
                            }
                            int iA092 = c6oj.A09();
                            int iA075 = c6oj.A07();
                            c6oj.A0Y(6);
                            int iA05 = Util.A05(ByteOrder.LITTLE_ENDIAN, c6oj.A09());
                            int iA093 = c6oj.A05() > 0 ? c6oj.A09() : 0;
                            c133136NoA0M = AbstractC50863Ofy.A0M();
                            c133136NoA0M.A02(str2);
                            c133136NoA0M.A04 = iA092;
                            c133136NoA0M.A0J = iA075;
                            if (str2.equals("audio/raw") && iA05 != 0) {
                                c133136NoA0M.A0F = iA05;
                            }
                            if (str2.equals("audio/mp4a-latm") && iA093 > 0) {
                                byte[] bArr = new byte[iA093];
                                c6oj.A0a(bArr, 0, iA093);
                                c133136NoA0M.A0a = ImmutableList.m411of((Object) bArr);
                            }
                            C132756Mc c132756McA0O22222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                            C54677RIb c54677RIb22222 = new C54677RIb();
                            c54677RIb22222.A00 = c132756McA0O22222;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            interfaceC55771Rp6A00 = c54677RIb22222;
                        } else {
                            sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Ignoring strf box for unsupported track type: ");
                            switch (iA00) {
                                case -2:
                                    str = "none";
                                    break;
                                case -1:
                                    str = XplatRemoteAsset.UNKNOWN;
                                    break;
                                case 0:
                                case 1:
                                case 2:
                                default:
                                    str = "?";
                                    break;
                                case 3:
                                    str = "text";
                                    break;
                            }
                            sbA0k.append(str);
                            AbstractC116545dq.A04("StreamFormatChunk", sbA0k.toString());
                        }
                    case 1751742049:
                        int iA076 = c6oj.A07();
                        c6oj.A0Y(8);
                        int iA077 = c6oj.A07();
                        int iA078 = c6oj.A07();
                        c6oj.A0Y(4);
                        c6oj.A07();
                        c6oj.A0Y(12);
                        C54679RId c54679RId = new C54679RId();
                        c54679RId.A01 = iA076;
                        c54679RId.A00 = iA077;
                        c54679RId.A02 = iA078;
                        interfaceC55771Rp6 = c54679RId;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        interfaceC55771Rp6A00 = interfaceC55771Rp6;
                        break;
                    case 1752331379:
                        int iA079 = c6oj.A07();
                        c6oj.A0Y(12);
                        c6oj.A07();
                        int iA0710 = c6oj.A07();
                        int iA0711 = c6oj.A07();
                        c6oj.A0Y(4);
                        int iA0712 = c6oj.A07();
                        int iA0713 = c6oj.A07();
                        c6oj.A0Y(4);
                        int iA0714 = c6oj.A07();
                        C54680RIe c54680RIe = new C54680RIe();
                        c54680RIe.A04 = iA079;
                        c54680RIe.A03 = iA0710;
                        c54680RIe.A01 = iA0711;
                        c54680RIe.A00 = iA0712;
                        c54680RIe.A05 = iA0713;
                        c54680RIe.A02 = iA0714;
                        interfaceC55771Rp6 = c54680RIe;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        interfaceC55771Rp6A00 = interfaceC55771Rp6;
                        break;
                    case 1852994675:
                        String strA0Q = c6oj.A0Q(StandardCharsets.UTF_8, c6oj.A05());
                        C54678RIc c54678RIc = new C54678RIc();
                        c54678RIc.A00 = strA0Q;
                        interfaceC55771Rp6 = c54678RIc;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        interfaceC55771Rp6A00 = interfaceC55771Rp6;
                        break;
                }
                c6oj.A0X(iA072);
                c6oj.A0W(i2);
            }
            if (interfaceC55771Rp6A00.getType() == 1752331379) {
                iA00 = ((C54680RIe) interfaceC55771Rp6A00).A00();
            }
            builderA0x.add((Object) interfaceC55771Rp6A00);
            c6oj.A0X(iA072);
            c6oj.A0W(i2);
        }
        ImmutableList immutableListBuild = builderA0x.build();
        C54681RIf c54681RIf = new C54681RIf();
        c54681RIf.A00 = i;
        c54681RIf.A01 = immutableListBuild;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54681RIf;
    }

    public InterfaceC55771Rp6 A01(Class cls) {
        C4GG it = this.A01.iterator();
        while (it.hasNext()) {
            InterfaceC55771Rp6 interfaceC55771Rp6 = (InterfaceC55771Rp6) it.next();
            if (interfaceC55771Rp6.getClass() == cls) {
                return interfaceC55771Rp6;
            }
        }
        return null;
    }

    @Override // p000X.InterfaceC55771Rp6
    public int getType() {
        return this.A00;
    }
}
