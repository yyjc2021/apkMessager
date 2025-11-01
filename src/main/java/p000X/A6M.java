package p000X;

import com.facebook.common.util.TriState;
import com.facebook.contacts.graphql.Contact;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.user.model.AlohaProxyUser;
import com.facebook.user.model.AlohaUser;
import com.facebook.user.model.Name;
import com.facebook.user.model.NeoUserStatusSetting;
import com.facebook.user.model.NeoUserStatusTag;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A6M {
    public static final InterfaceC21935Acu A00 = new AAM();

    /* JADX WARN: Removed duplicated region for block: B:17:0x0066 A[PHI: r3
      0x0066: PHI (r3v2 int) = (r3v1 int), (r3v1 int), (r3v3 int) binds: [B:12:0x003a, B:14:0x0040, B:16:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(Name name, C1EN c1en) {
        String strA00;
        int i;
        int iIndexOf;
        int iIndexOf2;
        if (name == null || (strA00 = name.A00()) == null) {
            return 0;
        }
        String str = name.firstName;
        int[] iArrCopyOfRange = new int[2];
        if (str == null || (iIndexOf2 = strA00.indexOf(str)) <= -1) {
            i = 0;
        } else {
            int iCodePointCount = strA00.codePointCount(0, iIndexOf2);
            int iCodePointCount2 = str.codePointCount(0, str.length());
            c1en.A08(3);
            c1en.A0C(2, iCodePointCount2, 0);
            c1en.A0C(1, iCodePointCount, 0);
            c1en.A09(0, (byte) 1);
            iArrCopyOfRange[0] = c1en.A02();
            i = 1;
        }
        String str2 = name.lastName;
        if (str2 == null || (iIndexOf = strA00.indexOf(str2)) <= -1) {
            iArrCopyOfRange = Arrays.copyOfRange(iArrCopyOfRange, 0, i);
        } else {
            int iCodePointCount3 = strA00.codePointCount(0, iIndexOf);
            int iCodePointCount4 = str2.codePointCount(0, str2.length());
            c1en.A08(3);
            c1en.A0C(2, iCodePointCount4, 0);
            c1en.A0C(1, iCodePointCount3, 0);
            c1en.A09(0, (byte) 3);
            iArrCopyOfRange[i] = c1en.A02();
            i++;
            if (i != 2) {
            }
        }
        int length = iArrCopyOfRange.length;
        c1en.A0D(4, length, 4);
        for (int i2 = length - 1; i2 >= 0; i2--) {
            c1en.A06(iArrCopyOfRange[i2]);
        }
        int iA03 = c1en.A03();
        int iA04 = c1en.A04(strA00);
        c1en.A08(2);
        c1en.A0A(1, iA04);
        c1en.A0A(0, iA03);
        return c1en.A02();
    }

    public static int A01(C1EN c1en, String str, int i) {
        if (str == null) {
            return 0;
        }
        int iA04 = c1en.A04(str);
        c1en.A08(2);
        c1en.A0C(1, i, 0);
        c1en.A0A(0, iA04);
        return c1en.A02();
    }

    public static int A02(ByteBuffer byteBuffer, int i, int i2) {
        int i3 = i + i2;
        return i3 + byteBuffer.getInt(i3);
    }

    public static EnumC121675o9 A03(byte b) {
        return b != 1 ? b != 2 ? b != 3 ? b != 4 ? b != 5 ? EnumC121675o9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE : EnumC121675o9.CAN_REQUEST : EnumC121675o9.OUTGOING_REQUEST : EnumC121675o9.INCOMING_REQUEST : EnumC121675o9.ARE_FRIENDS : EnumC121675o9.CANNOT_REQUEST;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Contact A04(ByteBuffer byteBuffer) throws NumberFormatException {
        C1CS c1cs;
        long j;
        byte bA00;
        short s;
        short s2;
        byte bA002;
        Tree result;
        Tree result2;
        String str;
        short s3;
        byte bA003;
        C198069Xa c198069Xa = new C198069Xa();
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBuffer.order(byteOrder);
        c198069Xa.A00 = byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position();
        c198069Xa.A01 = byteBuffer;
        C176728My c176728My = new C176728My();
        c176728My.A0a = AbstractC165647oU.A0Y(c198069Xa);
        c176728My.A0d = AbstractC165647oU.A0Z(c198069Xa, 6);
        C198119Xf c198119Xf = new C198119Xf();
        int iA06 = c198069Xa.A06();
        if (iA06 != 0) {
            AbstractC165647oU.A1G(c198069Xa, c198119Xf, iA06);
        } else {
            c198119Xf = null;
        }
        c176728My.A0P = A06(c198119Xf);
        C198119Xf c198119Xf2 = new C198119Xf();
        int iA07 = c198069Xa.A07();
        if (iA07 != 0) {
            AbstractC165647oU.A1G(c198069Xa, c198119Xf2, iA07);
        } else {
            c198119Xf2 = null;
        }
        c176728My.A0Q = A06(c198119Xf2);
        int iA08 = c198069Xa.A08(42);
        c176728My.A0I = (iA08 == 0 || (bA003 = AbstractC165647oU.A00(c198069Xa, iA08)) == 0) ? C8N0.CONTACT : bA003 != 1 ? bA003 != 2 ? C8N0.UNSET_OR_UNRECOGNIZED_ENUM_VALUE : C8N0.NON_CONTACT : C8N0.SOFT_CONTACT;
        c176728My.A0C = AbstractC165647oU.A0A(c198069Xa, 20) * 1000;
        ImmutableList.Builder builder = ImmutableList.builder();
        int iA082 = c198069Xa.A08(18);
        if (iA082 != 0) {
            int iA0A = c198069Xa.A0A(iA082);
            for (int i = 0; i < iA0A; i++) {
                C198079Xb c198079Xb = new C198079Xb();
                int iA083 = c198069Xa.A08(18);
                if (iA083 != 0) {
                    int iA01 = C18P.A01(c198069Xa, iA083, i);
                    ByteBuffer byteBuffer2 = c198069Xa.A01;
                    c198079Xb.A00 = iA01;
                    c198079Xb.A01 = byteBuffer2;
                    Object obj = HTY.A01;
                    TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("ContactEntry", C64Z.class, 783275292);
                    C198089Xc c198089Xc = new C198089Xc();
                    int iA084 = c198079Xb.A08(6);
                    if (iA084 != 0) {
                        AbstractC165647oU.A1G(c198079Xb, c198089Xc, iA084);
                        TreeBuilderJNI treeBuilderJNI2 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("ContactField", C64Z.class, -1067737532);
                        int iA04 = c198089Xc.A04();
                        if (iA04 != 0) {
                            int iA072 = AbstractC165647oU.A07(c198089Xc, iA04);
                            ByteBuffer byteBuffer3 = c198089Xc.A01;
                            TreeBuilderJNI treeBuilderJNI3 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("TextWithEntities", C64Z.class, -1025386077);
                            int iA09 = C18N.A09(byteBuffer3, iA072);
                            if (4 >= byteBuffer3.getShort(iA09) || (s3 = byteBuffer3.getShort(iA09 + 4)) == 0) {
                                str = null;
                            } else {
                                int iA02 = A02(byteBuffer3, s3, iA072);
                                if (byteBuffer3.hasArray()) {
                                    str = new String(byteBuffer3.array(), byteBuffer3.arrayOffset() + iA02 + 4, byteBuffer3.getInt(iA02), C1EN.A0A);
                                } else {
                                    ByteBuffer byteBufferOrder = byteBuffer3.duplicate().order(byteOrder);
                                    int i2 = byteBufferOrder.getInt(iA02);
                                    byte[] bArr = new byte[i2];
                                    byteBufferOrder.position(iA02 + 4);
                                    byteBufferOrder.get(bArr);
                                    str = new String(bArr, 0, i2, C1EN.A0A);
                                }
                            }
                            treeBuilderJNI3.setString("text", str);
                            result2 = treeBuilderJNI3.getResult(C58462jc.class, -1025386077);
                        } else {
                            result2 = null;
                        }
                        treeBuilderJNI2.setTree("value", result2);
                        result = treeBuilderJNI2.getResult(C58462jc.class, -1067737532);
                    } else {
                        result = null;
                    }
                    treeBuilderJNI.setTree("primary_field", result);
                    builder.add((Object) treeBuilderJNI.getResult(C9EE.class, 783275292));
                }
            }
        }
        c176728My.A0W = builder.build();
        c176728My.A0Y = AbstractC201979iC.A00(A00, c198069Xa);
        c176728My.A0v = AbstractC165647oU.A1P(c198069Xa, 28);
        int iA085 = c198069Xa.A08(36);
        c176728My.A0L = (iA085 == 0 || (bA002 = AbstractC165647oU.A00(c198069Xa, iA085)) == 0) ? EnumC198399Yu.UNKNOWN : bA002 != 1 ? bA002 != 2 ? bA002 != 3 ? EnumC198399Yu.UNSET_OR_UNRECOGNIZED_ENUM_VALUE : EnumC198399Yu.CONNECTION : EnumC198399Yu.FOLLOWER : EnumC198399Yu.FRIENDS;
        c176728My.A0z = AbstractC165647oU.A1P(c198069Xa, 38);
        int iA086 = c198069Xa.A08(44);
        if (iA086 == 0) {
            c1cs = C1CS.A05;
        } else {
            byte bA004 = AbstractC165647oU.A00(c198069Xa, iA086);
            if (bA004 == 1) {
                c1cs = C1CS.A04;
            } else if (bA004 == 2) {
                c1cs = C1CS.A02;
            } else if (bA004 == 3) {
                c1cs = C1CS.A03;
            }
        }
        c176728My.A0T = c1cs;
        C9Xj c9Xj = new C9Xj();
        int iA087 = c198069Xa.A08(22);
        if (iA087 != 0) {
            AbstractC165647oU.A1G(c198069Xa, c9Xj, iA087);
            int iA05 = c9Xj.A05();
            c176728My.A0o = iA05 != 0 ? C18O.A0i(c9Xj, iA05) : null;
            c176728My.A0B = c9Xj.A0C();
        }
        C9Xj c9Xj2 = new C9Xj();
        int iA088 = c198069Xa.A08(24);
        if (iA088 != 0) {
            AbstractC165647oU.A1G(c198069Xa, c9Xj2, iA088);
            int iA052 = c9Xj2.A05();
            c176728My.A0Z = iA052 != 0 ? C18O.A0i(c9Xj2, iA052) : null;
            c176728My.A05 = c9Xj2.A0C();
        }
        C9Xj c9Xj3 = new C9Xj();
        int iA089 = c198069Xa.A08(26);
        if (iA089 != 0) {
            AbstractC165647oU.A1G(c198069Xa, c9Xj3, iA089);
            int iA053 = c9Xj3.A05();
            c176728My.A0e = iA053 != 0 ? C18O.A0i(c9Xj3, iA053) : null;
            c176728My.A06 = c9Xj3.A0C();
        }
        C9XW c9xw = new C9XW();
        int iA042 = c198069Xa.A04();
        if (iA042 != 0) {
            AbstractC165647oU.A1G(c198069Xa, c9xw, iA042);
            C9Xi c9Xi = new C9Xi();
            int iA0810 = c9xw.A08(6);
            if (iA0810 != 0) {
                AbstractC165647oU.A1G(c9xw, c9Xi, iA0810);
            } else {
                c9Xi = null;
            }
            C26W c26wA05 = A05(c9Xi);
            c176728My.A0n = AbstractC165647oU.A0Y(c9xw);
            c176728My.A00 = AbstractC165647oU.A03(c9xw, c9xw.A07());
            c176728My.A04 = AbstractC165647oU.A03(c9xw, c9xw.A08(14));
            c176728My.A0p = AbstractC165647oU.A1P(c9xw, 16);
            int iA0811 = c9xw.A08(28);
            c176728My.A0J = A03(iA0811 != 0 ? AbstractC165647oU.A00(c9xw, iA0811) : (byte) 0);
            c176728My.A0M = TriState.valueOf(AbstractC165647oU.A1P(c9xw, 18));
            c176728My.A0t = AbstractC165647oU.A1P(c9xw, 20);
            c176728My.A0G = AbstractC165647oU.A0A(c9xw, 22) * 1000;
            c176728My.A0q = AbstractC165647oU.A1P(c9xw, 24);
            c176728My.A0y = AbstractC165647oU.A1P(c9xw, 40);
            int iA0812 = c9xw.A08(32);
            int iA0A2 = iA0812 != 0 ? c9xw.A0A(iA0812) : 0;
            ImmutableList.Builder builder2 = ImmutableList.builder();
            for (int i3 = 0; i3 < iA0A2; i3++) {
                int iA0813 = c9xw.A08(32);
                builder2.add((Object) (iA0813 != 0 ? c9xw.A0B(c9xw.A09(iA0813) + (i3 * 4)) : null));
            }
            c176728My.A0X = builder2.build();
            c176728My.A14 = AbstractC165647oU.A1P(c9xw, 34);
            c176728My.A0O = c26wA05;
            c176728My.A03 = AbstractC165647oU.A03(c9xw, c9xw.A08(36));
            c176728My.A0m = AbstractC165647oU.A0Z(c9xw, c26wA05 == C26W.A09 ? 84 : 38);
            c176728My.A0w = AbstractC165647oU.A1P(c9xw, 44);
            c176728My.A0U = A07(c9xw);
            c176728My.A0V = A08(c9xw);
            c176728My.A02 = AbstractC165647oU.A03(c9xw, c9xw.A08(48));
            c176728My.A0r = AbstractC165647oU.A1P(c9xw, 50);
            int iA0814 = c9xw.A08(52);
            long j2 = 0;
            if ((iA0814 != 0 ? C18O.A0i(c9xw, iA0814) : null) == null) {
                j = 0;
            } else {
                int iA0815 = c9xw.A08(52);
                j = Long.parseLong(iA0815 != 0 ? C18O.A0i(c9xw, iA0815) : null);
            }
            c176728My.A0F = j;
            c176728My.A0s = AbstractC165647oU.A1P(c9xw, 58);
            c176728My.A0k = AbstractC165647oU.A0Z(c9xw, 60);
            c176728My.A15 = AbstractC165647oU.A1P(c9xw, 68);
            C198129Xg c198129Xg = new C198129Xg();
            int iA0816 = c9xw.A08(74);
            if (iA0816 != 0) {
                AbstractC165647oU.A1G(c9xw, c198129Xg, iA0816);
            } else {
                c198129Xg = null;
            }
            NeoUserStatusSetting neoUserStatusSetting = null;
            NeoUserStatusTag neoUserStatusTag = null;
            if (c198129Xg != null) {
                int iA0817 = c198129Xg.A08(4);
                if (iA0817 != 0) {
                    int iA073 = AbstractC165647oU.A07(c198129Xg, iA0817);
                    ByteBuffer byteBuffer4 = c198129Xg.A01;
                    int iA092 = C18N.A09(byteBuffer4, iA073);
                    String strA03 = (4 >= byteBuffer4.getShort(iA092) || (s2 = byteBuffer4.getShort(iA092 + 4)) == 0) ? null : ECQ.A03(byteBuffer4, s2 + iA073);
                    int iA093 = C18N.A09(byteBuffer4, iA073);
                    neoUserStatusTag = new NeoUserStatusTag(strA03, (6 >= byteBuffer4.getShort(iA093) || (s = byteBuffer4.getShort(iA093 + 6)) == 0) ? null : ECQ.A03(byteBuffer4, s + iA073));
                }
                neoUserStatusSetting = new NeoUserStatusSetting(neoUserStatusTag, AbstractC165647oU.A06(c198129Xg, c198129Xg.A08(6)), AbstractC165647oU.A06(c198129Xg, c198129Xg.A04()));
            }
            c176728My.A0R = neoUserStatusSetting;
            c176728My.A0l = AbstractC165647oU.A0Z(c9xw, 78);
            int iA0818 = c9xw.A08(76);
            c176728My.A0N = (iA0818 == 0 || AbstractC165647oU.A00(c9xw, iA0818) == 0) ? C8Mz.NOT_FOLLOWING : C8Mz.FOLLOWING;
            c176728My.A12 = AbstractC165647oU.A1P(c9xw, 86);
            c176728My.A11 = AbstractC165647oU.A1P(c9xw, 88);
            int iA0819 = c9xw.A08(92);
            c176728My.A0K = (iA0819 == 0 || (bA00 = AbstractC165647oU.A00(c9xw, iA0819)) == 0) ? C8N1.REACHABLE : bA00 != 1 ? C8N1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE : C8N1.UNREACHABLE_USER_TYPE;
            c176728My.A09 = AbstractC165647oU.A06(c9xw, c9xw.A08(94));
            int iA0820 = c9xw.A08(96);
            if (iA0820 != 0 && C18O.A0i(c9xw, iA0820) != null) {
                int iA0821 = c9xw.A08(96);
                j2 = Long.parseLong(iA0821 != 0 ? C18O.A0i(c9xw, iA0821) : null);
            }
            c176728My.A0E = j2;
            c176728My.A10 = AbstractC165647oU.A1P(c9xw, 98);
            c176728My.A01 = AbstractC165647oU.A03(c9xw, c9xw.A08(100));
            C198099Xd c198099Xd = new C198099Xd();
            int iA043 = c9xw.A04();
            if (iA043 != 0) {
                AbstractC165647oU.A1G(c9xw, c198099Xd, iA043);
                int iA062 = AbstractC165647oU.A06(c198099Xd, c198099Xd.A08(6));
                int iA063 = AbstractC165647oU.A06(c198099Xd, c198099Xd.A05());
                c176728My.A08 = iA062;
                c176728My.A07 = iA063;
            }
            C9XZ c9xz = new C9XZ();
            int iA064 = c9xw.A06();
            if (iA064 != 0) {
                AbstractC165647oU.A1G(c9xw, c9xz, iA064);
                c176728My.A0j = AbstractC165647oU.A0Y(c9xz);
            }
            C198109Xe c198109Xe = new C198109Xe();
            int iA0822 = c9xw.A08(82);
            if (iA0822 != 0) {
                AbstractC165647oU.A1G(c9xw, c198109Xe, iA0822);
                c176728My.A0A = AbstractC165647oU.A06(c198109Xe, c198109Xe.A05());
            }
        }
        return new Contact(c176728My);
    }

    public static C26W A05(C9Xi c9Xi) {
        if (c9Xi == null) {
            return C26W.A0H;
        }
        String strA0Y = AbstractC165647oU.A0Y(c9Xi);
        if ("User".equals(strA0Y)) {
            return C26W.A0I;
        }
        if ("Page".equals(strA0Y)) {
            return C26W.A0C;
        }
        if ("UnavailableMessagingActor".equals(strA0Y)) {
            return C26W.A0G;
        }
        if ("ReducedMessagingActor".equals(strA0Y)) {
            return C26W.A0F;
        }
        C26W c26w = C26W.A0D;
        if (c26w.graphQlParamValue.equals(strA0Y)) {
            return c26w;
        }
        C26W c26w2 = C26W.A09;
        if (c26w2.graphQlParamValue.equals(strA0Y)) {
            return c26w2;
        }
        C18960nH.A0D(A6M.class, "Malformed contact type name: %s", strA0Y);
        return C26W.A0H;
    }

    public static Name A06(C198119Xf c198119Xf) {
        int iA08;
        short s;
        short s2;
        short s3;
        short s4;
        short s5;
        String strSubstring = null;
        if (c198119Xf == null || (iA08 = c198119Xf.A08(6)) == 0 || C18O.A0i(c198119Xf, iA08) == null) {
            return new Name(null, null, null);
        }
        String strA0Z = AbstractC165647oU.A0Z(c198119Xf, 6);
        int iA05 = c198119Xf.A05();
        int iA0A = iA05 != 0 ? c198119Xf.A0A(iA05) : 0;
        String strSubstring2 = null;
        for (int i = 0; i < iA0A; i++) {
            int iA082 = c198119Xf.A08(4);
            if (iA082 != 0) {
                int iA01 = C18P.A01(c198119Xf, iA082, i);
                ByteBuffer byteBuffer = c198119Xf.A01;
                int iA09 = C18N.A09(byteBuffer, iA01);
                if (4 < byteBuffer.getShort(iA09) && (s = byteBuffer.getShort(iA09 + 4)) != 0) {
                    byte b = byteBuffer.get(s + iA01);
                    if (b == 1) {
                        int iA092 = C18N.A09(byteBuffer, iA01);
                        int i2 = (6 >= byteBuffer.getShort(iA092) || (s3 = byteBuffer.getShort(iA092 + 6)) == 0) ? 0 : byteBuffer.getInt(s3 + iA01);
                        int iA093 = C18N.A09(byteBuffer, iA01);
                        int i3 = (8 >= byteBuffer.getShort(iA093) || (s2 = byteBuffer.getShort(iA093 + 8)) == 0) ? 0 : byteBuffer.getInt(s2 + iA01);
                        int iOffsetByCodePoints = strA0Z.offsetByCodePoints(0, i2);
                        strSubstring = strA0Z.substring(iOffsetByCodePoints, strA0Z.offsetByCodePoints(iOffsetByCodePoints, i3));
                    } else if (b == 3) {
                        int iA094 = C18N.A09(byteBuffer, iA01);
                        int i4 = (6 >= byteBuffer.getShort(iA094) || (s5 = byteBuffer.getShort(iA094 + 6)) == 0) ? 0 : byteBuffer.getInt(s5 + iA01);
                        int iA095 = C18N.A09(byteBuffer, iA01);
                        int i5 = (8 >= byteBuffer.getShort(iA095) || (s4 = byteBuffer.getShort(iA095 + 8)) == 0) ? 0 : byteBuffer.getInt(s4 + iA01);
                        int iOffsetByCodePoints2 = strA0Z.offsetByCodePoints(0, i4);
                        strSubstring2 = strA0Z.substring(iOffsetByCodePoints2, strA0Z.offsetByCodePoints(iOffsetByCodePoints2, i5));
                    }
                }
            }
        }
        return new Name(strSubstring, strSubstring2, strA0Z);
    }

    public static ImmutableList A07(C9XW c9xw) {
        short s;
        short s2;
        short s3;
        int iA08 = c9xw.A08(46);
        if (iA08 == 0) {
            return ImmutableList.m410of();
        }
        int iA07 = AbstractC165647oU.A07(c9xw, iA08);
        ByteBuffer byteBuffer = c9xw.A01;
        ImmutableList.Builder builder = ImmutableList.builder();
        int iA09 = C18N.A09(byteBuffer, iA07);
        if (4 < byteBuffer.getShort(iA09) && (s = byteBuffer.getShort(iA09 + 4)) != 0) {
            int i = byteBuffer.getInt(A02(byteBuffer, s, iA07));
            for (int i2 = 0; i2 < i; i2++) {
                int iA092 = C18N.A09(byteBuffer, iA07);
                if (4 < byteBuffer.getShort(iA092) && (s2 = byteBuffer.getShort(iA092 + 4)) != 0) {
                    int iA02 = A02(byteBuffer, A02(byteBuffer, s2, iA07) + 4, i2 * 4);
                    C9XX c9xx = new C9XX();
                    int iA093 = C18N.A09(byteBuffer, iA02);
                    if (4 < byteBuffer.getShort(iA093) && (s3 = byteBuffer.getShort(iA093 + 4)) != 0) {
                        c9xx.A00 = A02(byteBuffer, s3, iA02);
                        c9xx.A01 = byteBuffer;
                        String strA0Z = AbstractC165647oU.A0Z(c9xx, 4);
                        C198119Xf c198119Xf = new C198119Xf();
                        int iA082 = c9xx.A08(6);
                        if (iA082 != 0) {
                            AbstractC165647oU.A1G(c9xx, c198119Xf, iA082);
                        } else {
                            c198119Xf = null;
                        }
                        if (strA0Z != null && c198119Xf != null) {
                            Name nameA06 = A06(c198119Xf);
                            AlohaUser alohaUser = new AlohaUser();
                            alohaUser.fbId = strA0Z;
                            alohaUser.name = nameA06;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add((Object) alohaUser);
                        }
                    }
                }
            }
        }
        return builder.build();
    }

    public static ImmutableList A08(C9XW c9xw) {
        short s;
        short s2;
        short s3;
        int iA08;
        int iA082 = c9xw.A08(72);
        if (iA082 == 0) {
            return ImmutableList.m410of();
        }
        int iA07 = AbstractC165647oU.A07(c9xw, iA082);
        ByteBuffer byteBuffer = c9xw.A01;
        ImmutableList.Builder builder = ImmutableList.builder();
        int iA09 = C18N.A09(byteBuffer, iA07);
        if (4 < byteBuffer.getShort(iA09) && (s = byteBuffer.getShort(iA09 + 4)) != 0) {
            int i = byteBuffer.getInt(A02(byteBuffer, s, iA07));
            for (int i2 = 0; i2 < i; i2++) {
                int iA092 = C18N.A09(byteBuffer, iA07);
                if (4 < byteBuffer.getShort(iA092) && (s2 = byteBuffer.getShort(iA092 + 4)) != 0) {
                    int iA02 = A02(byteBuffer, A02(byteBuffer, s2, iA07) + 4, i2 * 4);
                    C9XY c9xy = new C9XY();
                    int iA093 = C18N.A09(byteBuffer, iA02);
                    if (4 < byteBuffer.getShort(iA093) && (s3 = byteBuffer.getShort(iA093 + 4)) != 0) {
                        c9xy.A00 = A02(byteBuffer, s3, iA02);
                        c9xy.A01 = byteBuffer;
                        String strA0Z = AbstractC165647oU.A0Z(c9xy, 4);
                        C198119Xf c198119Xf = new C198119Xf();
                        int iA083 = c9xy.A08(6);
                        if (iA083 != 0) {
                            AbstractC165647oU.A1G(c9xy, c198119Xf, iA083);
                        } else {
                            c198119Xf = null;
                        }
                        if (strA0Z != null && c198119Xf != null && (iA08 = c198119Xf.A08(6)) != 0 && C18O.A0i(c198119Xf, iA08) != null) {
                            builder.add((Object) new AlohaProxyUser(strA0Z, AbstractC165647oU.A0Z(c198119Xf, 6)));
                        }
                    }
                }
            }
        }
        return builder.build();
    }
}
