package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.6An, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130146An implements C68G {
    public static final C130146An A00 = new C130146An();
    public static final InterfaceC21907AcR A01 = C130156Ao.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x007c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[LOOP:1: B:51:0x00c0->B:91:?, LOOP_END, SYNTHETIC] */
    @Override // p000X.C68G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) throws NoSuchMethodException, SecurityException {
        Integer nullableInteger;
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        InterfaceC165277nf interfaceC165277nfA0H;
        C9DZ c9dzAAJ;
        C7A8 c7a8;
        C7AE c7aeA0E;
        Integer num;
        Object objBPU;
        if (c6dj != 0) {
            ECS ecs = (ECS) c6dj;
            if (ecs.mResultSet.getCount() > 0 && c6dj.AZp(0) == 7 && ((nullableInteger = ecs.mResultSet.getNullableInteger(0, 37)) != null || ((objBPU = c6dj.BPU()) != null && (nullableInteger = AbstractC93744aC.A0X(TraceFieldType.ContentType, ((AbstractC187648sH) objBPU).A00)) != null))) {
                int iIntValue = nullableInteger.intValue();
                if (iIntValue != 2009 && iIntValue != 3009) {
                    if (iIntValue == 3040) {
                        Integer num2 = C0RG.A0C;
                        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
                        if (interfaceC114275YqBPU != null && (c139056fGAgD = interfaceC114275YqBPU.AgD()) != null && (c139066fHA0E = c139056fGAgD.A0E()) != null && (interfaceC165277nfA0H = c139066fHA0E.A0H()) != null && (c9dzAAJ = interfaceC165277nfA0H.AAJ()) != null) {
                            ImmutableList immutableListA07 = c9dzAAJ.A07("sections", C7G8.class);
                            if (!immutableListA07.isEmpty() && (!(immutableListA07 instanceof Collection) || !immutableListA07.isEmpty())) {
                                Iterator<E> it = immutableListA07.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    AbstractC187648sH abstractC187648sHA00 = C1519278x.A00(it);
                                    if (AbstractC93754aD.A01(abstractC187648sHA00) == 11223231) {
                                        ImmutableList immutableListA072 = new C7GR(abstractC187648sHA00.A00).A07("items", C7GQ.class);
                                        if (!immutableListA072.isEmpty()) {
                                            if (!(immutableListA072 instanceof Collection) || !immutableListA072.isEmpty()) {
                                                Iterator<E> it2 = immutableListA072.iterator();
                                                while (it2.hasNext()) {
                                                    C7GS c7gs = (C7GS) new C7GU(AbstractC93744aC.A11(it2)).A02(C7GS.class, "data");
                                                    if (c7gs != null && AbstractC93754aD.A01(c7gs) == -1409607813 && (c7a8 = (C7A8) new C7A3(c7gs.A00).A02(C7A8.class, "preview")) != null && (c7aeA0E = c7a8.A0E()) != null) {
                                                        EnumC198439Yy enumC198439Yy = (EnumC198439Yy) c7aeA0E.A09("decoration_type", EnumC198439Yy.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                                                        if (enumC198439Yy == null) {
                                                            num = C0RG.A01;
                                                            if (num != num2) {
                                                            }
                                                        } else {
                                                            int iOrdinal = enumC198439Yy.ordinal();
                                                            if (iOrdinal == 4) {
                                                                num = C0RG.A0Y;
                                                            } else if (iOrdinal == 9) {
                                                                num = C0RG.A00;
                                                            } else if (iOrdinal == 8) {
                                                                num = num2;
                                                            }
                                                            if (num != num2) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return new C186288pk(C0RG.A00);
            }
        }
        return null;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
