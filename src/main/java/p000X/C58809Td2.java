package p000X;

import android.os.BaseBundle;
import android.os.Bundle;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.Td2 */
/* loaded from: classes11.dex */
public final class C58809Td2 implements UB2 {
    public C57234SjL A00;

    public static TS3 A00(C58809Td2 c58809Td2) {
        return c58809Td2.A00.A00("ccu_upload_contacts_event");
    }

    public static void A01(BaseBundle baseBundle, TS3 ts3) {
        ts3.A00.A0B("full_upload", Boolean.valueOf(baseBundle.getBoolean("full_upload")));
    }

    public static void A02(BaseBundle baseBundle, TS3 ts3, String str) {
        ts3.A00.A0C(str, Long.valueOf(baseBundle.getLong(str)));
    }

    public static void A03(BaseBundle baseBundle, TS3 ts3, String str) {
        ts3.A00.A0C(str, Integer.valueOf(baseBundle.getInt(str)));
    }

    private void A04(Bundle bundle) {
        TS3 ts3A00 = this.A00.A00("ccu_contacts_upload_failed_event");
        if (TS3.A02(ts3A00)) {
            TS3.A01(bundle, ts3A00, "failure_reason");
            TS3.A01(bundle, ts3A00, "failure_message");
            A01(bundle, ts3A00);
            A02(bundle, ts3A00, "last_upload_success_time");
            A02(bundle, ts3A00, "time_spent");
            A03(bundle, ts3A00, "num_of_retries");
            TS3.A01(bundle, ts3A00, "ccu_session_id");
            TS3.A00(bundle, ts3A00, Property.SYMBOL_Z_ORDER_SOURCE);
        }
    }

    public static void A05(TS3 ts3, String str, String str2, String str3) {
        ts3.A00.A0D("action", str);
        if (str2 != null) {
            ts3.A00.A0D(str3, str2);
        }
    }

    public void A06(String str, String str2, String str3) {
        TS3 ts3A00 = this.A00.A00("contact_importer_enable_ccu_event");
        if (TS3.A02(ts3A00)) {
            ts3A00.A00.A0D("legal_screen_entry_source", str);
            ts3A00.A00.A0D("current_client_ccu_status", str2);
            ts3A00.A00.A0D("current_server_ccu_status", str3);
            ts3A00.A03();
        }
    }

    public void A07(String str, String str2, String str3) {
        TS3 ts3A00 = this.A00.A00(AbstractC93724aA.A00(325));
        if (TS3.A02(ts3A00)) {
            ts3A00.A00.A0D("entry_point", "background_job_new_protocol_remote_setting");
            ts3A00.A00.A0D("action", str);
            if (str2 != null) {
                ts3A00.A00.A0D("failure_reason", str2);
            }
            if (str3 != null) {
                ts3A00.A00.A0D("fdid", str3);
            }
            ts3A00.A03();
        }
    }

    @Override // p000X.UB2
    public void BrF(Bundle bundle) {
        A04(bundle);
        String string = bundle.getString("family_device_id");
        String string2 = bundle.getString("ccu_session_id");
        TS3 ts3A00 = A00(this);
        if (TS3.A02(ts3A00)) {
            A05(ts3A00, "batch_upload_failure", string, "family_device_id");
            if (string2 != null) {
                ts3A00.A00.A0D("ccu_session_id", string2);
            }
            ts3A00.A03();
        }
    }

    @Override // p000X.UB2
    public void BrG(Bundle bundle) {
        TS3 ts3A00 = this.A00.A00("ccu_contacts_upload_information_event");
        if (TS3.A02(ts3A00)) {
            ts3A00.A00.A0D("upload_step", "batch_upload_succeed");
            A01(bundle, ts3A00);
            A03(bundle, ts3A00, "batch_index");
            A03(bundle, ts3A00, "batch_size");
            A03(bundle, ts3A00, "contacts_upload_count");
            A03(bundle, ts3A00, "add_count");
            A03(bundle, ts3A00, "remove_count");
            A03(bundle, ts3A00, "update_count");
            A02(bundle, ts3A00, "time_spent");
            A03(bundle, ts3A00, "num_of_retries");
            TS3.A00(bundle, ts3A00, "ccu_session_id");
        }
        String string = bundle.getString("family_device_id");
        String string2 = bundle.getString("ccu_session_id");
        TS3 ts3A002 = A00(this);
        if (TS3.A02(ts3A002)) {
            A05(ts3A002, "batch_upload_succeed", string, "family_device_id");
            if (string2 != null) {
                ts3A002.A00.A0D("ccu_session_id", string2);
            }
            ts3A002.A03();
        }
    }

    @Override // p000X.UB2
    public void Bvz(Bundle bundle) {
        A04(bundle);
        String string = bundle.getString("family_device_id");
        String string2 = bundle.getString("ccu_session_id");
        TS3 ts3A00 = A00(this);
        if (TS3.A02(ts3A00)) {
            A05(ts3A00, "close_session_failure", string, "family_device_id");
            if (string2 != null) {
                ts3A00.A00.A0D("ccu_session_id", string2);
            }
            ts3A00.A03();
        }
    }

    @Override // p000X.UB2
    public void Bw0(Bundle bundle) {
        TS3 ts3A00 = this.A00.A00("ccu_contacts_upload_succeeded_event");
        if (TS3.A02(ts3A00)) {
            A01(bundle, ts3A00);
            A02(bundle, ts3A00, "last_upload_success_time");
            A02(bundle, ts3A00, "time_spent");
            A03(bundle, ts3A00, "num_of_retries");
            TS3.A00(bundle, ts3A00, "ccu_session_id");
        }
        String string = bundle.getString("family_device_id");
        String string2 = bundle.getString("ccu_session_id");
        TS3 ts3A002 = A00(this);
        if (TS3.A02(ts3A002)) {
            if (string2 != null) {
                ts3A002.A00.A0D("ccu_session_id", string2);
            }
            A05(ts3A002, "close_session_success", string, "family_device_id");
            ts3A002.A03();
        }
    }

    @Override // p000X.UB2
    public void Byh(Bundle bundle) {
        A04(bundle);
        String string = bundle.getString("family_device_id");
        String string2 = bundle.getString("failure_reason");
        String string3 = bundle.getString("ccu_session_id");
        TS3 ts3A00 = A00(this);
        if (TS3.A02(ts3A00)) {
            A05(ts3A00, "create_session_failure", string2, "failure_reason");
            if (string != null) {
                ts3A00.A00.A0D("family_device_id", string);
            }
            if (string3 != null) {
                ts3A00.A00.A0D("ccu_session_id", string3);
            }
            ts3A00.A03();
        }
    }

    @Override // p000X.UB2
    public void Byi(Bundle bundle) {
        TS3 ts3A00 = this.A00.A00("ccu_create_session_check_sync_event");
        if (TS3.A02(ts3A00)) {
            ts3A00.A00.A0B("in_sync", Boolean.valueOf(bundle.getBoolean("in_sync")));
            TS3.A01(bundle, ts3A00, "root_hash");
            A02(bundle, ts3A00, "last_upload_success_time");
            A02(bundle, ts3A00, "time_spent");
            A03(bundle, ts3A00, "num_of_retries");
            TS3.A00(bundle, ts3A00, "ccu_session_id");
        }
        String string = bundle.getString("family_device_id");
        String string2 = bundle.getString("ccu_session_id");
        TS3 ts3A002 = A00(this);
        if (TS3.A02(ts3A002)) {
            if (string2 != null) {
                ts3A002.A00.A0D("ccu_session_id", string2);
            }
            A05(ts3A002, "create_session_success", string, "family_device_id");
            ts3A002.A03();
        }
    }

    @Override // p000X.UB2
    public void CLo(Bundle bundle) {
        TS3 ts3A00 = this.A00.A00("ccu_contacts_upload_information_event");
        if (TS3.A02(ts3A00)) {
            ts3A00.A00.A0D("upload_step", "batch_upload");
            A01(bundle, ts3A00);
            A03(bundle, ts3A00, "batch_index");
            A03(bundle, ts3A00, "batch_size");
            A03(bundle, ts3A00, "contacts_upload_count");
            A03(bundle, ts3A00, "add_count");
            A03(bundle, ts3A00, "remove_count");
            A03(bundle, ts3A00, "update_count");
            A02(bundle, ts3A00, "time_spent");
            A03(bundle, ts3A00, "num_of_retries");
            TS3.A00(bundle, ts3A00, "ccu_session_id");
        }
        String string = bundle.getString("family_device_id");
        String string2 = bundle.getString("ccu_session_id");
        TS3 ts3A002 = A00(this);
        if (TS3.A02(ts3A002)) {
            A05(ts3A002, "batch_upload_start", string, "family_device_id");
            if (string2 != null) {
                ts3A002.A00.A0D("ccu_session_id", string2);
            }
            ts3A002.A03();
        }
    }

    @Override // p000X.UB2
    public void CLp(Bundle bundle) {
        TS3 ts3A00 = this.A00.A00("ccu_contacts_upload_information_event");
        if (TS3.A02(ts3A00)) {
            ts3A00.A00.A0D("upload_step", "close_session");
            A01(bundle, ts3A00);
            A03(bundle, ts3A00, "total_batch_count");
            A03(bundle, ts3A00, "contacts_upload_count");
            A03(bundle, ts3A00, "add_count");
            A03(bundle, ts3A00, "remove_count");
            A03(bundle, ts3A00, "update_count");
            A03(bundle, ts3A00, "phonebook_size");
            A02(bundle, ts3A00, "max_contacts_to_upload");
            A02(bundle, ts3A00, "time_spent");
            A03(bundle, ts3A00, "num_of_retries");
            String string = bundle.getString("ccu_session_id");
            if (string != null) {
                ts3A00.A00.A0D("ccu_session_id", string);
            }
            ts3A00.A03();
        }
        String string2 = bundle.getString("family_device_id");
        String string3 = bundle.getString("ccu_session_id");
        TS3 ts3A002 = A00(this);
        if (TS3.A02(ts3A002)) {
            A05(ts3A002, "close_session_start", string2, "family_device_id");
            if (string3 != null) {
                ts3A002.A00.A0D("ccu_session_id", string3);
            }
            ts3A002.A03();
        }
    }

    @Override // p000X.UB2
    public void CLq(Bundle bundle) {
        String string = bundle.getString("family_device_id");
        TS3 ts3A00 = A00(this);
        if (TS3.A02(ts3A00)) {
            A05(ts3A00, "pre_ccu_check", string, "family_device_id");
            ts3A00.A03();
        }
    }

    @Override // p000X.UB2
    public void CW9(Bundle bundle) {
        TS3 ts3A00 = this.A00.A00("ccu_contacts_upload_information_event");
        if (TS3.A02(ts3A00)) {
            ts3A00.A00.A0D("upload_step", AbstractC165597oP.A00(499));
            A01(bundle, ts3A00);
            TS3.A01(bundle, ts3A00, Property.SYMBOL_Z_ORDER_SOURCE);
            A03(bundle, ts3A00, "batch_size");
            A03(bundle, ts3A00, "num_of_retries");
            A03(bundle, ts3A00, "contacts_upload_count");
            A02(bundle, ts3A00, "time_spent");
            ts3A00.A03();
        }
        String string = bundle.getString("family_device_id");
        TS3 ts3A002 = A00(this);
        if (TS3.A02(ts3A002)) {
            A05(ts3A002, "create_session_start", string, "family_device_id");
            ts3A002.A03();
        }
    }

    @Override // p000X.UB2
    public void CcW(Bundle bundle) {
        TS3 ts3A00 = this.A00.A00("ccu_contacts_upload_failed_event");
        if (TS3.A02(ts3A00)) {
            TS3.A00(bundle, ts3A00, "failure_reason");
        }
        String string = bundle.getString("family_device_id");
        String string2 = bundle.getString("failure_reason");
        TS3 ts3A002 = A00(this);
        if (TS3.A02(ts3A002)) {
            A05(ts3A002, "pre_ccu_check_failed", string, "family_device_id");
            if (string2 != null) {
                ts3A002.A00.A0D("failure_reason", string2);
            }
            ts3A002.A03();
        }
    }
}
