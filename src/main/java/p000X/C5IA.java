package p000X;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.5IA */
/* loaded from: classes4.dex */
public abstract class C5IA {
    public static final C5IC A00(Function1 function1, C5I4 c5i4) {
        C24750yX.A0G(c5i4, 0);
        C5IB c5ib = new C5IB();
        C5I6 c5i6 = c5i4.A00;
        c5ib.A0A = c5i6.A09;
        c5ib.A0B = c5i6.A0A;
        c5ib.A0C = c5i6.A0B;
        c5ib.A0D = c5i6.A0C;
        c5ib.A0E = c5i6.A0D;
        c5ib.A02 = c5i6.A02;
        c5ib.A08 = c5i6.A07;
        c5ib.A01 = c5i6.A01;
        c5ib.A00 = c5i6.A00;
        c5ib.A0F = c5i6.A0E;
        c5ib.A09 = c5i6.A08;
        c5ib.A07 = c5i6.A06;
        c5ib.A04 = c5i6.A03;
        c5ib.A05 = c5i6.A04;
        c5ib.A06 = c5i6.A05;
        c5ib.A0G = c5i6.A0F;
        c5ib.A03 = c5i4.A02;
        function1.invoke(c5ib);
        boolean z = c5ib.A0G;
        if (z) {
            if (!C24750yX.areEqual(c5ib.A01, "type")) {
                throw AnonymousClass001.A0L("Class discriminator should not be specified when array polymorphism is specified");
            }
            if (c5ib.A00 != C0RG.A0C) {
                throw AnonymousClass001.A0L("useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state.");
            }
        }
        boolean z2 = c5ib.A0E;
        String str = c5ib.A02;
        boolean zAreEqual = C24750yX.areEqual(str, "    ");
        if (z2) {
            if (!zAreEqual) {
                for (int i = 0; i < str.length(); i++) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        throw AbstractC10760Rg.A04("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ", str);
                    }
                }
            }
        } else if (!zAreEqual) {
            throw AnonymousClass001.A0L("Indent should not be specified when default printing mode is used");
        }
        boolean z3 = c5ib.A0A;
        boolean z4 = c5ib.A0C;
        boolean z5 = c5ib.A0D;
        boolean z6 = c5ib.A06;
        boolean z7 = c5ib.A0E;
        boolean z8 = c5ib.A0B;
        boolean z9 = c5ib.A08;
        C5I6 c5i62 = new C5I6(c5ib.A00, str, c5ib.A01, z3, z4, z5, z6, z7, z8, z9, z, c5ib.A05, c5ib.A0F, c5ib.A09, c5ib.A07, c5ib.A04);
        C5I8 c5i8 = c5ib.A03;
        C24750yX.A0G(c5i8, 2);
        C5IC c5ic = new C5IC(c5i62, c5i8);
        C5I8 c5i82 = c5ic.A02;
        if (!C24750yX.areEqual(c5i82, C5I7.A00)) {
            C5I6 c5i63 = c5ic.A00;
            boolean z10 = c5i63.A0F;
            String str2 = c5i63.A01;
            Iterator itA12 = AnonymousClass001.A12(c5i82.A00);
            if (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                entryA13.getKey();
                entryA13.getValue();
                throw C18N.A16();
            }
            Iterator itA122 = AnonymousClass001.A12(c5i82.A04);
            while (itA122.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                Object key = entryA132.getKey();
                Iterator itA123 = AnonymousClass001.A12((Map) entryA132.getValue());
                while (itA123.hasNext()) {
                    Map.Entry entryA133 = AnonymousClass001.A13(itA123);
                    InterfaceC09800Mt interfaceC09800Mt = (InterfaceC09800Mt) entryA133.getKey();
                    C47R c47r = (C47R) entryA133.getValue();
                    C24750yX.A0K(key, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                    C24750yX.A0K(interfaceC09800Mt, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                    C24750yX.A0K(c47r, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                    C24750yX.A0G(interfaceC09800Mt, 1);
                    C24750yX.A0G(c47r, 2);
                    SerialDescriptor descriptor = c47r.getDescriptor();
                    AbstractC52807Ptj abstractC52807PtjAvE = descriptor.AvE();
                    if ((abstractC52807PtjAvE instanceof C5IM) || C24750yX.areEqual(abstractC52807PtjAvE, C5J0.A00)) {
                        StringBuilder sbA0n = AnonymousClass001.A0n("Serializer for ");
                        sbA0n.append(AbstractC069208n.A01(((C08O) interfaceC09800Mt).A00));
                        sbA0n.append(" can't be registered as a subclass for polymorphic serialization because its kind ");
                        sbA0n.append(abstractC52807PtjAvE);
                        throw AnonymousClass001.A0M(" is not concrete. To work with multiple hierarchies, register it as a base class.", sbA0n);
                    }
                    if (!z10) {
                        if (C24750yX.areEqual(abstractC52807PtjAvE, C5IN.A00) || C24750yX.areEqual(abstractC52807PtjAvE, C5IO.A00) || (abstractC52807PtjAvE instanceof AbstractC55417RhX) || (abstractC52807PtjAvE instanceof C55418RhY)) {
                            StringBuilder sbA0n2 = AnonymousClass001.A0n("Serializer for ");
                            sbA0n2.append(AbstractC069208n.A01(((C08O) interfaceC09800Mt).A00));
                            sbA0n2.append(" of kind ");
                            sbA0n2.append(abstractC52807PtjAvE);
                            throw AnonymousClass001.A0M(" cannot be serialized polymorphically with class discriminator.", sbA0n2);
                        }
                        int iAlP = descriptor.AlP();
                        for (int i2 = 0; i2 < iAlP; i2++) {
                            String strAlO = descriptor.AlO(i2);
                            if (C24750yX.areEqual(strAlO, str2)) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("Polymorphic serializer for ");
                                sbA0k.append(interfaceC09800Mt);
                                sbA0k.append(" has property '");
                                sbA0k.append(strAlO);
                                throw AnonymousClass001.A0M("' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism", sbA0k);
                            }
                        }
                    }
                }
            }
            Iterator itA124 = AnonymousClass001.A12(c5i82.A02);
            while (itA124.hasNext()) {
                Map.Entry entryA134 = AnonymousClass001.A13(itA124);
                Object key2 = entryA134.getKey();
                Object value = entryA134.getValue();
                C24750yX.A0K(key2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                C24750yX.A0K(value, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"value\")] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>");
                C07260Aa.A04(value, 1);
            }
            Iterator itA125 = AnonymousClass001.A12(c5i82.A01);
            while (itA125.hasNext()) {
                Map.Entry entryA135 = AnonymousClass001.A13(itA125);
                Object key3 = entryA135.getKey();
                Object value2 = entryA135.getValue();
                C24750yX.A0K(key3, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                C24750yX.A0K(value2, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"className\")] kotlin.String?, kotlinx.serialization.DeserializationStrategy<kotlin.Any>?>");
                C07260Aa.A04(value2, 1);
            }
        }
        return c5ic;
    }
}
