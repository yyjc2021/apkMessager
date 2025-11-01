package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import redex.C$StoreFenceHelper;

/* renamed from: X.OkY, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51126OkY {
    public int A00;
    public final AbstractC1518178l A01;
    public final boolean A02;
    public final boolean A03;

    public C51126OkY(C5I6 c5i6, AbstractC1518178l abstractC1518178l) {
        C24750yX.A0G(abstractC1518178l, 2);
        this.A01 = abstractC1518178l;
        this.A02 = c5i6.A0C;
        this.A03 = c5i6.A06;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(C11040So c11040So, InterfaceC09350Kg interfaceC09350Kg, C51126OkY c51126OkY) {
        C29008Dky c29008Dky;
        byte bA06;
        LinkedHashMap linkedHashMapA10;
        AbstractC1518178l abstractC1518178l;
        if (C29008Dky.A02(34, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(c51126OkY, interfaceC09350Kg, 34);
            }
        }
        Object obj = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 != 0) {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            Object obj2 = c29008Dky.A04;
            linkedHashMapA10 = (LinkedHashMap) c29008Dky.A03;
            c51126OkY = (C51126OkY) c29008Dky.A02;
            c11040So = (C11040So) c29008Dky.A01;
            C0AX.A01(obj);
            linkedHashMapA10.put(obj2, obj);
            AbstractC1518178l abstractC1518178l2 = c51126OkY.A01;
            byte bA04 = abstractC1518178l2.A04();
            if (bA04 != 4) {
                if (bA04 != 7) {
                    AbstractC1518178l.A02("Expected end of the object or comma", abstractC1518178l2);
                    throw C0RU.createAndThrow();
                }
                return new JsonObject(linkedHashMapA10);
            }
            bA06 = 4;
            abstractC1518178l = c51126OkY.A01;
            if (abstractC1518178l.A0H()) {
                if (bA06 == 6) {
                    abstractC1518178l.A06((byte) 7);
                } else if (bA06 == 4) {
                    if (!c51126OkY.A03) {
                        AbstractC53957Qjq.A03("object", abstractC1518178l);
                        throw C0RU.createAndThrow();
                    }
                    abstractC1518178l.A06((byte) 7);
                }
                return new JsonObject(linkedHashMapA10);
            }
            String strA0B = c51126OkY.A02 ? abstractC1518178l.A0B() : abstractC1518178l.A0A();
            abstractC1518178l.A06((byte) 5);
            C0Es c0Es = C0Es.A00;
            c29008Dky.A01 = c11040So;
            c29008Dky.A02 = c51126OkY;
            c29008Dky.A03 = linkedHashMapA10;
            c29008Dky.A04 = strA0B;
            c29008Dky.A00 = 1;
            c11040So.A02 = c29008Dky;
            c11040So.A01 = c0Es;
            return c0ay;
        }
        C0AX.A01(obj);
        AbstractC1518178l abstractC1518178l3 = c51126OkY.A01;
        bA06 = abstractC1518178l3.A06((byte) 6);
        if (abstractC1518178l3.A05() == 4) {
            AbstractC1518178l.A02("Unexpected leading comma", abstractC1518178l3);
            throw C0RU.createAndThrow();
        }
        linkedHashMapA10 = C18N.A10();
        abstractC1518178l = c51126OkY.A01;
        if (abstractC1518178l.A0H()) {
        }
    }

    public static final JsonArray A01(C51126OkY c51126OkY) {
        AbstractC1518178l abstractC1518178l = c51126OkY.A01;
        byte bA04 = abstractC1518178l.A04();
        if (abstractC1518178l.A05() != 4) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            while (true) {
                if (!abstractC1518178l.A0H()) {
                    if (bA04 == 8) {
                        abstractC1518178l.A06((byte) 9);
                    } else if (bA04 == 4) {
                        if (!c51126OkY.A03) {
                            AbstractC53957Qjq.A03("array", abstractC1518178l);
                        }
                        abstractC1518178l.A06((byte) 9);
                    }
                    JsonArray jsonArray = new JsonArray();
                    jsonArray.A00 = arrayListA0t;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jsonArray;
                }
                arrayListA0t.add(c51126OkY.A03());
                bA04 = abstractC1518178l.A04();
                if (bA04 != 4) {
                    boolean zA1P = AnonymousClass001.A1P(bA04, 9);
                    int i = abstractC1518178l.A00;
                    if (!zA1P) {
                        abstractC1518178l.A0G(AbstractC93724aA.A00(671), "", i);
                        break;
                    }
                }
            }
        } else {
            AbstractC1518178l.A02("Unexpected leading comma", abstractC1518178l);
        }
        throw C0RU.createAndThrow();
    }

    public static final JsonPrimitive A02(C51126OkY c51126OkY, boolean z) {
        String strA0B;
        if (c51126OkY.A02 || !z) {
            strA0B = c51126OkY.A01.A0B();
            if (!z && C24750yX.areEqual(strA0B, StrictModeDI.empty)) {
                return JsonNull.A00;
            }
        } else {
            strA0B = c51126OkY.A01.A0A();
        }
        return new JsonLiteral(strA0B, z);
    }

    public final JsonElement A03() {
        String strA0Z;
        JsonElement jsonObject;
        Object objInvoke;
        AbstractC1518178l abstractC1518178l = this.A01;
        byte bA05 = abstractC1518178l.A05();
        boolean z = true;
        if (bA05 != 1) {
            if (bA05 != 0) {
                if (bA05 == 6) {
                    int i = this.A00 + 1;
                    this.A00 = i;
                    if (i == 200) {
                        C55247Rdm c55247Rdm = new C55247Rdm(null, this);
                        C0Es c0Es = C0Es.A00;
                        C11040So c11040So = new C11040So();
                        c11040So.A03 = c55247Rdm;
                        c11040So.A01 = c0Es;
                        c11040So.A02 = c11040So;
                        Object obj = AnonymousClass105.A00;
                        c11040So.A00 = obj;
                        while (true) {
                            objInvoke = c11040So.A00;
                            InterfaceC09350Kg interfaceC09350Kg = c11040So.A02;
                            if (interfaceC09350Kg == null) {
                                break;
                            }
                            if (C24750yX.areEqual(obj, objInvoke)) {
                                try {
                                    Function3 function3 = c11040So.A03;
                                    Object obj2 = c11040So.A01;
                                    if (function3 instanceof AbstractC09620Lt) {
                                        C07260Aa.A04(function3, 3);
                                        objInvoke = function3.invoke(c11040So, obj2, interfaceC09350Kg);
                                    } else {
                                        C24750yX.A0G(function3, 0);
                                        InterfaceC09530Lf context = interfaceC09350Kg.getContext();
                                        Object anonymousClass179 = context == C0AR.A00 ? new AnonymousClass179(interfaceC09350Kg) : new AnonymousClass175(interfaceC09350Kg, context);
                                        C07260Aa.A04(function3, 3);
                                        objInvoke = function3.invoke(c11040So, obj2, anonymousClass179);
                                    }
                                } catch (Throwable th) {
                                    interfaceC09350Kg.resumeWith(new C0AK(th));
                                }
                                if (objInvoke != C0AY.A02) {
                                }
                            } else {
                                c11040So.A00 = obj;
                            }
                            interfaceC09350Kg.resumeWith(objInvoke);
                        }
                        C0AX.A01(objInvoke);
                        jsonObject = (JsonElement) objInvoke;
                    } else {
                        byte bA06 = abstractC1518178l.A06((byte) 6);
                        if (abstractC1518178l.A05() != 4) {
                            LinkedHashMap linkedHashMapA10 = C18N.A10();
                            while (true) {
                                if (abstractC1518178l.A0H()) {
                                    String strA0B = this.A02 ? abstractC1518178l.A0B() : abstractC1518178l.A0A();
                                    abstractC1518178l.A06((byte) 5);
                                    linkedHashMapA10.put(strA0B, A03());
                                    bA06 = abstractC1518178l.A04();
                                    if (bA06 != 4) {
                                        if (bA06 != 7) {
                                            strA0Z = "Expected end of the object or comma";
                                        }
                                    }
                                } else if (bA06 == 6) {
                                    abstractC1518178l.A06((byte) 7);
                                } else if (bA06 == 4) {
                                    if (!this.A03) {
                                        AbstractC53957Qjq.A03("object", abstractC1518178l);
                                    }
                                    abstractC1518178l.A06((byte) 7);
                                }
                            }
                            jsonObject = new JsonObject(linkedHashMapA10);
                        } else {
                            strA0Z = "Unexpected leading comma";
                        }
                    }
                    this.A00--;
                    return jsonObject;
                }
                if (bA05 == 8) {
                    return A01(this);
                }
                strA0Z = AbstractC10760Rg.A0Z("Cannot read Json element because of unexpected ", QB1.A00(bA05));
                AbstractC1518178l.A02(strA0Z, abstractC1518178l);
                throw C0RU.createAndThrow();
            }
            z = false;
        }
        return A02(this, z);
    }
}
